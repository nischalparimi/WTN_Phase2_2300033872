package com.wtn.agriculture.auth.api;

/** Internal service result; the refresh token is only written to an HttpOnly response cookie. */
public record IssuedSession(AuthResponse response, String refreshToken) {
}
