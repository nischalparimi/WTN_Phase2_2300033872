package com.wtn.agriculture.auth;

import java.time.Clock;
import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.wtn.agriculture.auth.api.RegistrationRequest;
import com.wtn.agriculture.auth.model.Role;
import com.wtn.agriculture.auth.repository.RefreshTokenRepository;
import com.wtn.agriculture.auth.repository.RevokedAccessTokenRepository;
import com.wtn.agriculture.auth.repository.UserAccountRepository;
import com.wtn.agriculture.auth.security.JwtTokenService;
import com.wtn.agriculture.auth.service.AuthenticationService;
import com.wtn.agriculture.auth.service.EmailAlreadyRegisteredException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthenticationServiceMockitoTest {
    @Mock UserAccountRepository users;
    @Mock RefreshTokenRepository refreshTokens;
    @Mock RevokedAccessTokenRepository revokedAccessTokens;
    @Mock org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;
    @Mock org.springframework.security.authentication.AuthenticationManager authenticationManager;
    @Mock JwtTokenService jwtTokens;
    @Mock Clock clock;

    @InjectMocks AuthenticationService authenticationService;

    @Test
    void duplicateEmailStopsBeforeHashingPasswordOrIssuingTokens() {
        when(users.existsByEmail("existing@test.invalid")).thenReturn(true);
        RegistrationRequest request = new RegistrationRequest("Existing User", "existing@test.invalid",
                "Farmer-Password-1234", Role.FARMER);

        assertThatThrownBy(() -> authenticationService.register(request))
                .isInstanceOf(EmailAlreadyRegisteredException.class);

        verify(users).existsByEmail("existing@test.invalid");
        verify(users, never()).saveAndFlush(org.mockito.ArgumentMatchers.any());
        verifyNoInteractions(passwordEncoder, authenticationManager, jwtTokens, refreshTokens, revokedAccessTokens);
    }
}
