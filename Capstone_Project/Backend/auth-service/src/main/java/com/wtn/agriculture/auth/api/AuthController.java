package com.wtn.agriculture.auth.api;

import java.time.Instant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseCookie;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.Duration;
import com.wtn.agriculture.auth.model.UserAccount;
import com.wtn.agriculture.auth.service.AuthenticationService;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Registration, login, token rotation, logout, and role-protected identity routes")
public class AuthController {
    private final AuthenticationService authenticationService;
    private final String refreshCookieName;
    private final boolean secureCookie;
    private final Duration refreshTtl;

    public AuthController(AuthenticationService authenticationService,
                          @Value("${auth.cookie.name:agri_refresh}") String refreshCookieName,
                          @Value("${auth.cookie.secure:true}") boolean secureCookie,
                          @Value("${auth.jwt.refresh-ttl}") Duration refreshTtl) {
        this.authenticationService = authenticationService;
        this.refreshCookieName = refreshCookieName;
        this.secureCookie = secureCookie;
        this.refreshTtl = refreshTtl;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a Farmer or Customer account")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegistrationRequest request) {
        return issue(authenticationService.register(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate with email and password")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return issue(authenticationService.login(request), HttpStatus.OK);
    }

    @PostMapping("/refresh")
    @Operation(summary = "Rotate a refresh token and issue a new access token")
    public ResponseEntity<AuthResponse> refresh(@CookieValue(name = "${auth.cookie.name:agri_refresh}", required = false) String cookie) {
        return issue(authenticationService.refresh(cookie), HttpStatus.OK);
    }

    @PostMapping("/logout")
    @Operation(summary = "Revoke the supplied refresh token and the current access token")
    public ResponseEntity<MessageResponse> logout(@CookieValue(name = "${auth.cookie.name:agri_refresh}", required = false) String cookie, Authentication authentication) {
        String tokenId = null;
        Instant expiresAt = null;
        if (authentication instanceof JwtAuthenticationToken jwtAuthentication) {
            tokenId = jwtAuthentication.getToken().getId();
            expiresAt = jwtAuthentication.getToken().getExpiresAt();
        }
        authenticationService.logout(cookie, tokenId, expiresAt);
        return ResponseEntity.ok().header(org.springframework.http.HttpHeaders.SET_COOKIE, clearCookie().toString())
                .body(new MessageResponse("Session tokens were revoked."));
    }

    @GetMapping("/me")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Return the current account")
    public UserResponse me(@AuthenticationPrincipal Jwt jwt) {
        return UserResponse.from(authenticationService.findByEmail(jwt.getSubject()));
    }

    @GetMapping("/farmers/protected")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Farmer-only authorization check")
    public UserResponse farmerOnly(@AuthenticationPrincipal Jwt jwt) {
        return UserResponse.from(authenticationService.findByEmail(jwt.getSubject()));
    }

    @GetMapping("/customers/protected")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Customer-only authorization check")
    public UserResponse customerOnly(@AuthenticationPrincipal Jwt jwt) {
        return UserResponse.from(authenticationService.findByEmail(jwt.getSubject()));
    }

    @GetMapping("/admin/protected")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Admin-only authorization check")
    public UserResponse adminOnly(@AuthenticationPrincipal Jwt jwt) {
        return UserResponse.from(authenticationService.findByEmail(jwt.getSubject()));
    }

    @PostMapping("/admin/users")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Create an Admin account; requires an existing Admin")
    public ResponseEntity<AuthResponse> createAdmin(@Valid @RequestBody AdminUserRequest request) {
        return issue(authenticationService.createAdmin(request), HttpStatus.CREATED);
    }

    private ResponseEntity<AuthResponse> issue(IssuedSession issued, HttpStatus status) {
        return ResponseEntity.status(status).header(org.springframework.http.HttpHeaders.SET_COOKIE, cookie(issued.refreshToken()).toString()).body(issued.response());
    }

    private ResponseCookie cookie(String value) {
        return ResponseCookie.from(refreshCookieName, value).httpOnly(true).secure(secureCookie)
                .sameSite("Strict").path("/api/auth").maxAge(refreshTtl).build();
    }

    private ResponseCookie clearCookie() {
        return ResponseCookie.from(refreshCookieName, "").httpOnly(true).secure(secureCookie)
                .sameSite("Strict").path("/api/auth").maxAge(Duration.ZERO).build();
    }
}
