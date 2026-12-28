package com.wipro.kafkalab;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class StudentRegistrationListener {
    private final List<StudentRegisteredEvent> received = new CopyOnWriteArrayList<>();

    @KafkaListener(topics = "student-events", groupId = "marks-service")
    public void onStudentRegistered(StudentRegisteredEvent event) {
        received.add(event);
        System.out.printf("Marks Service received registration: studentId=%d name=%s%n", event.studentId(), event.studentName());
    }

    public List<StudentRegisteredEvent> receivedEvents() {
        return List.copyOf(received);
    }
}
