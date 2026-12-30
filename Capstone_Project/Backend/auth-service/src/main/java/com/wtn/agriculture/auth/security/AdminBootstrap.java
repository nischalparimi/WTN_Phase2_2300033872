package com.wtn.agriculture.auth.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import com.wtn.agriculture.auth.service.AuthenticationService;

@Component
@ConditionalOnProperty(name = "auth.admin.bootstrap-enabled", havingValue = "true")
public class AdminBootstrap implements ApplicationRunner {
    private final AuthenticationService authenticationService;
    private final String email;
    private final String fullName;
    private final String password;

    public AdminBootstrap(AuthenticationService authenticationService,
                          @Value("${AUTH_ADMIN_EMAIL:}") String email,
                          @Value("${AUTH_ADMIN_FULL_NAME:Marketplace Administrator}") String fullName,
                          @Value("${AUTH_ADMIN_PASSWORD:}") String password) {
        this.authenticationService = authenticationService;
        this.email = email;
        this.fullName = fullName;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!StringUtils.hasText(email) || !StringUtils.hasText(password) || password.length() < 12) {
            throw new IllegalStateException("Enabled Admin bootstrap requires AUTH_ADMIN_EMAIL and a unique AUTH_ADMIN_PASSWORD of at least 12 characters.");
        }
        authenticationService.bootstrapAdmin(email, fullName, password);
    }
}
