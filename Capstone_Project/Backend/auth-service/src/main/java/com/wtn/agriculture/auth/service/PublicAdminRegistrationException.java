package com.wtn.agriculture.auth.service;

public class PublicAdminRegistrationException extends RuntimeException {
    public PublicAdminRegistrationException() { super("Public registration is limited to FARMER and CUSTOMER roles."); }
}
