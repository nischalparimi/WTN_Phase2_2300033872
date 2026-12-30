package com.wtn.agriculture.auth.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.wtn.agriculture.auth.repository.UserAccountRepository;

@Service
public class AccountDetailsService implements UserDetailsService {
    private final UserAccountRepository users;

    public AccountDetailsService(UserAccountRepository users) {
        this.users = users;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return users.findByEmail(email.trim().toLowerCase())
                .map(account -> User.withUsername(account.getEmail())
                        .password(account.getPasswordHash())
                        .authorities(account.getRoles().stream().map(role -> "ROLE_" + role.name()).toArray(String[]::new))
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("Account was not found."));
    }
}
