package com.wtn.agriculture.auth.security;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;
import com.wtn.agriculture.auth.model.UserAccount;

@Service
public class JwtTokenService {
    private final JwtEncoder encoder;
    private final Clock clock;
    private final String issuer;
    private final Duration accessTtl;

    public JwtTokenService(JwtEncoder encoder, Clock clock,
                           @Value("${auth.jwt.issuer}") String issuer,
                           @Value("${auth.jwt.access-ttl}") Duration accessTtl) {
        this.encoder = encoder;
        this.clock = clock;
        this.issuer = issuer;
        this.accessTtl = accessTtl;
    }

    public AccessToken createAccessToken(UserAccount user) {
        Instant issuedAt = Instant.now(clock);
        Instant expiresAt = issuedAt.plus(accessTtl);
        String tokenId = UUID.randomUUID().toString();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(issuedAt)
                .expiresAt(expiresAt)
                .subject(user.getEmail())
                .id(tokenId)
                .claim("uid", user.getId())
                .claim("roles", user.getRoles().stream().map(Enum::name).sorted().toList())
                .build();
        String value = encoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), claims)).getTokenValue();
        return new AccessToken(value, tokenId, accessTtl.toSeconds(), expiresAt);
    }

    public record AccessToken(String value, String tokenId, long expiresIn, Instant expiresAt) {
    }
}
