package com.wtn.agriculture.auth.service;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException() { super("Account was not found."); }
}
