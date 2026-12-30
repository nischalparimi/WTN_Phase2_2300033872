package com.wtn.agriculture.auth.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "auth_revoked_access_tokens")
public class RevokedAccessToken {
    @Id
    @Column(name = "token_id", length = 36)
    private String tokenId;

    @Column(name = "revoked_at", nullable = false)
    private Instant revokedAt;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    protected RevokedAccessToken() {
    }

    public RevokedAccessToken(String tokenId, Instant revokedAt, Instant expiresAt) {
        this.tokenId = tokenId;
        this.revokedAt = revokedAt;
        this.expiresAt = expiresAt;
    }
}
