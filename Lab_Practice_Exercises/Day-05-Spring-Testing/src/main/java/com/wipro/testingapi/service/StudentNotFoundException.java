package com.wipro.testingapi.service;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) { super("Student " + id + " was not found"); }
}
