package com.wipro.kafkalab;

public record StudentRegisteredEvent(Long studentId, String studentName, String email, String department) { }
