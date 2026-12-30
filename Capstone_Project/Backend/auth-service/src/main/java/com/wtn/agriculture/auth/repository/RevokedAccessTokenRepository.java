package com.wtn.agriculture.auth.repository;

import java.time.Instant;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wtn.agriculture.auth.model.RevokedAccessToken;

public interface RevokedAccessTokenRepository extends JpaRepository<RevokedAccessToken, String> {
    boolean existsByTokenIdAndExpiresAtAfter(String tokenId, Instant now);
}
