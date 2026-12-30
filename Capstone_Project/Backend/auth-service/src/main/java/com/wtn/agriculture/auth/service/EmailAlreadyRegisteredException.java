package com.wtn.agriculture.auth.service;

public class EmailAlreadyRegisteredException extends RuntimeException {
    public EmailAlreadyRegisteredException() { super("An account with this email already exists."); }
}
