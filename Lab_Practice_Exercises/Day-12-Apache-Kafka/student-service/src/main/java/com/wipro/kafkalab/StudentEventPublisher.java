package com.wipro.kafkalab;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class StudentEventPublisher {
    public static final String TOPIC = "student-events";
    private final KafkaTemplate<String, StudentRegisteredEvent> kafkaTemplate;

    public StudentEventPublisher(KafkaTemplate<String, StudentRegisteredEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(StudentRegisteredEvent event) throws Exception {
        kafkaTemplate.send(TOPIC, event.studentId().toString(), event).get(10, TimeUnit.SECONDS);
    }
}
