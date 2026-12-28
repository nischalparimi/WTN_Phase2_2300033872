package com.wipro.monolith.student;

import java.util.List;

public record Student(Long studentId, String studentName, String email, Long departmentId, List<Long> courseIds) { }
