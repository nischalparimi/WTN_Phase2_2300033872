package com.wtn.agriculture.farmer.service;

public class FarmerProfileNotFoundException extends RuntimeException {
    public FarmerProfileNotFoundException() { super("Farmer profile was not found."); }
}
