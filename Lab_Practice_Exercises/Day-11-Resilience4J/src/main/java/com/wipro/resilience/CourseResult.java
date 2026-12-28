package com.wipro.resilience;

public record CourseResult(Long courseId, String courseName, int credits, boolean fallback, String message) { }
