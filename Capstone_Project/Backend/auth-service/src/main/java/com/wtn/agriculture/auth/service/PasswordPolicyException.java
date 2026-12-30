package com.wtn.agriculture.auth.service;

public class PasswordPolicyException extends RuntimeException {
    public PasswordPolicyException() { super("Password must not exceed BCrypt's 72-byte input limit."); }
}
