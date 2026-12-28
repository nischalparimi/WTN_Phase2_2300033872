package com.wipro.kafkalab;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentRegistrationController {
    private final StudentEventPublisher publisher;

    public StudentRegistrationController(StudentEventPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping
    ResponseEntity<StudentRegisteredEvent> register(@RequestBody StudentRegisteredEvent event) throws Exception {
        publisher.publish(event);
        return ResponseEntity.accepted().body(event);
    }
}
