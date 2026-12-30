package com.wtn.agriculture.auth.service;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Set;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.wtn.agriculture.auth.api.AdminUserRequest;
import com.wtn.agriculture.auth.api.AuthResponse;
import com.wtn.agriculture.auth.api.LoginRequest;
import com.wtn.agriculture.auth.api.IssuedSession;
import com.wtn.agriculture.auth.api.RegistrationRequest;
import com.wtn.agriculture.auth.api.UserResponse;
import com.wtn.agriculture.auth.model.RefreshToken;
import com.wtn.agriculture.auth.model.RevokedAccessToken;
import com.wtn.agriculture.auth.model.Role;
import com.wtn.agriculture.auth.model.UserAccount;
import com.wtn.agriculture.auth.repository.RefreshTokenRepository;
import com.wtn.agriculture.auth.repository.RevokedAccessTokenRepository;
import com.wtn.agriculture.auth.repository.UserAccountRepository;
import com.wtn.agriculture.auth.security.JwtTokenService;

@Service
public class AuthenticationService {
    private static final SecureRandom RANDOM = new SecureRandom();

    private final UserAccountRepository users;
    private final RefreshTokenRepository refreshTokens;
    private final RevokedAccessTokenRepository revokedAccessTokens;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtTokens;
    private final Clock clock;
    private final Duration refreshTtl;

    public AuthenticationService(UserAccountRepository users,
                                 RefreshTokenRepository refreshTokens,
                                 RevokedAccessTokenRepository revokedAccessTokens,
                                 PasswordEncoder passwordEncoder,
                                 AuthenticationManager authenticationManager,
                                 JwtTokenService jwtTokens,
                                 Clock clock,
                                 @org.springframework.beans.factory.annotation.Value("${auth.jwt.refresh-ttl}") Duration refreshTtl) {
        this.users = users;
        this.refreshTokens = refreshTokens;
        this.revokedAccessTokens = revokedAccessTokens;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokens = jwtTokens;
        this.clock = clock;
        this.refreshTtl = refreshTtl;
    }

    @Transactional
    public IssuedSession register(RegistrationRequest request) {
        if (request.role() == Role.ADMIN) {
            throw new PublicAdminRegistrationException();
        }
        UserAccount user = createUser(request.email(), request.fullName(), request.password(), Set.of(request.role()));
        return issueTokens(user);
    }

    @Transactional
    public IssuedSession createAdmin(AdminUserRequest request) {
        UserAccount user = createUser(request.email(), request.fullName(), request.password(), Set.of(Role.ADMIN));
        return issueTokens(user);
    }

    @Transactional
    public UserAccount bootstrapAdmin(String email, String fullName, String password) {
        String normalizedEmail = normalizeEmail(email);
        validateBcryptPasswordLength(password);
        return users.findByEmail(normalizedEmail).map(existing -> {
            if (!existing.getRoles().contains(Role.ADMIN)) {
                throw new IllegalStateException("The configured bootstrap account already exists without the Admin role.");
            }
            return existing;
        }).orElseGet(() -> {
            UserAccount account = new UserAccount(normalizedEmail, fullName.trim(), passwordEncoder.encode(password),
                    Set.of(Role.ADMIN), Instant.now(clock));
            return users.saveAndFlush(account);
        });
    }

    @Transactional
    public IssuedSession login(LoginRequest request) {
        String email = normalizeEmail(request.email());
        if (request.password().getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            throw new InvalidCredentialsException();
        }
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, request.password()));
        } catch (BadCredentialsException exception) {
            throw new InvalidCredentialsException();
        }
        UserAccount user = users.findByEmail(email).orElseThrow(InvalidCredentialsException::new);
        return issueTokens(user);
    }

    @Transactional
    public IssuedSession refresh(String rawRefreshToken) {
        if (rawRefreshToken == null || rawRefreshToken.isBlank()) {
            throw new InvalidRefreshTokenException();
        }
        String oldHash = hashRefreshToken(rawRefreshToken);
        RefreshToken current = refreshTokens.findByTokenHashForUpdate(oldHash)
                .orElseThrow(InvalidRefreshTokenException::new);
        Instant now = Instant.now(clock);
        if (current.getRevokedAt() != null || !current.getExpiresAt().isAfter(now)) {
            throw new InvalidRefreshTokenException();
        }
        String replacement = newRefreshToken();
        String replacementHash = hashRefreshToken(replacement);
        current.revoke(now, replacementHash);
        refreshTokens.save(current);
        refreshTokens.save(new RefreshToken(current.getUser(), replacementHash, now, now.plus(refreshTtl)));
        return issueTokens(current.getUser(), replacement);
    }

    @Transactional
    public void logout(String rawRefreshToken, String accessTokenId, Instant accessTokenExpiry) {
        if (rawRefreshToken != null && !rawRefreshToken.isBlank()) {
            refreshTokens.findByTokenHashForUpdate(hashRefreshToken(rawRefreshToken))
                    .filter(token -> token.getRevokedAt() == null)
                    .ifPresent(token -> {
                        token.revoke(Instant.now(clock), null);
                        refreshTokens.save(token);
                    });
        }
        if (accessTokenId != null && accessTokenExpiry != null) {
            revokedAccessTokens.save(new RevokedAccessToken(accessTokenId, Instant.now(clock), accessTokenExpiry));
        }
    }

    @Transactional(readOnly = true)
    public UserAccount findByEmail(String email) {
        return users.findByEmail(normalizeEmail(email)).orElseThrow(AccountNotFoundException::new);
    }

    private UserAccount createUser(String email, String fullName, String password, Set<Role> roles) {
        String normalizedEmail = normalizeEmail(email);
        validateBcryptPasswordLength(password);
        if (users.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyRegisteredException();
        }
        UserAccount account = new UserAccount(normalizedEmail, fullName.trim(), passwordEncoder.encode(password),
                roles, Instant.now(clock));
        try {
            return users.saveAndFlush(account);
        } catch (DataIntegrityViolationException exception) {
            throw new EmailAlreadyRegisteredException();
        }
    }

    private IssuedSession issueTokens(UserAccount user) {
        return issueTokens(user, null);
    }

    private IssuedSession issueTokens(UserAccount user, String existingRawRefreshToken) {
        Instant now = Instant.now(clock);
        String rawRefresh = existingRawRefreshToken == null ? newRefreshToken() : existingRawRefreshToken;
        if (existingRawRefreshToken == null) {
            refreshTokens.save(new RefreshToken(user, hashRefreshToken(rawRefresh), now, now.plus(refreshTtl)));
        }
        JwtTokenService.AccessToken access = jwtTokens.createAccessToken(user);
        return new IssuedSession(new AuthResponse("Bearer", access.value(), access.expiresIn(), UserResponse.from(user)), rawRefresh);
    }

    private static String normalizeEmail(String email) {
        return email.trim().toLowerCase(java.util.Locale.ROOT);
    }

    private static void validateBcryptPasswordLength(String password) {
        if (password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            throw new PasswordPolicyException();
        }
    }

    private static String newRefreshToken() {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private static String hashRefreshToken(String rawToken) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(rawToken.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (java.security.NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 is unavailable.", exception);
        }
    }
}
