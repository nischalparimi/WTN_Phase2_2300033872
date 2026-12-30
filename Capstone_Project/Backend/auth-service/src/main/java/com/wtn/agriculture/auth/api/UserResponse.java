package com.wtn.agriculture.auth.api;

import java.time.Instant;
import java.util.Set;

import com.wtn.agriculture.auth.model.Role;
import com.wtn.agriculture.auth.model.UserAccount;

public record UserResponse(Long id, String email, String fullName, Set<Role> roles, Instant createdAt) {
    public static UserResponse from(UserAccount user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getFullName(), user.getRoles(), user.getCreatedAt());
    }
}
