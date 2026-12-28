package com.wipro.resilience;

import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.springframework.stereotype.Service;

@Service
public class CourseLookupService {
    private final CourseClient courseClient;
    private final io.github.resilience4j.circuitbreaker.CircuitBreaker circuitBreaker;

    public CourseLookupService(CourseClient courseClient, CircuitBreakerRegistry registry) {
        this.courseClient = courseClient;
        this.circuitBreaker = registry.circuitBreaker("courseService");
    }

    public CourseResult lookup(long courseId, boolean simulateFailure) {
        try {
            CourseResponse course = circuitBreaker.executeSupplier(() -> {
                if (simulateFailure) {
                    throw new IllegalStateException("Simulated Course Service outage");
                }
                return courseClient.getCourse(courseId);
            });
            return new CourseResult(course.courseId(), course.courseName(), course.credits(), false, "Course Service response");
        } catch (CallNotPermittedException exception) {
            return fallback(courseId, "Circuit is OPEN; request was not sent to Course Service");
        } catch (RuntimeException exception) {
            return fallback(courseId, "Course Service call failed; fallback response returned");
        }
    }

    private CourseResult fallback(long courseId, String message) {
        return new CourseResult(courseId, "Course temporarily unavailable", 0, true, message);
    }

    public String state() {
        return circuitBreaker.getState().name();
    }

    public void reset() {
        circuitBreaker.reset();
    }
}
