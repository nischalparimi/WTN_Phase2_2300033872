package com.wtn.agriculture.auth.api;

public record AuthResponse(String tokenType, String accessToken, long expiresIn, UserResponse user) {
}
