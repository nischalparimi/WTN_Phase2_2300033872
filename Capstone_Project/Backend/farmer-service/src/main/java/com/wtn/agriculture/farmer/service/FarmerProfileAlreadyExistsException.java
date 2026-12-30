package com.wtn.agriculture.farmer.service;

public class FarmerProfileAlreadyExistsException extends RuntimeException {
    public FarmerProfileAlreadyExistsException() { super("A farmer profile already exists for this account."); }
}
