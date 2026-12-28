package com.wipro.resilience;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CircuitBreakerController {
    private final CourseLookupService service;

    public CircuitBreakerController(CourseLookupService service) {
        this.service = service;
    }

    @GetMapping("/demo/courses/{courseId}")
    CourseResult course(@PathVariable long courseId,
                        @RequestParam(defaultValue = "false") boolean simulateFailure) {
        return service.lookup(courseId, simulateFailure);
    }

    @GetMapping("/demo/state")
    Map<String, String> state() {
        return Map.of("circuitBreaker", "courseService", "state", service.state());
    }

    @GetMapping("/demo/reset")
    Map<String, String> reset() {
        service.reset();
        return state();
    }
}
