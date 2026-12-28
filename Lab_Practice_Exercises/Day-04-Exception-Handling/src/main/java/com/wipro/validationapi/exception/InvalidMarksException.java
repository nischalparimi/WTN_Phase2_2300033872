package com.wipro.validationapi.exception;

public class InvalidMarksException extends RuntimeException {
    public InvalidMarksException(int marks) { super("Marks must be between 0 and 100; received " + marks); }
}
