package com.wtn.agriculture.auth.service;

public class InvalidRefreshTokenException extends RuntimeException {
    public InvalidRefreshTokenException() { super("Refresh token is invalid, expired, or has been revoked."); }
}
