package com.wipro.kafkalab;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentEventController {
    private final StudentRegistrationListener listener;

    public StudentEventController(StudentRegistrationListener listener) {
        this.listener = listener;
    }

    @GetMapping("/student-events")
    List<StudentRegisteredEvent> events() {
        return listener.receivedEvents();
    }
}
