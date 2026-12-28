package com.wipro.kafkalab;

import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class StudentEventPublisherTest {
    @Test
    void publishesRegistrationUsingStudentIdAsKey() throws Exception {
        @SuppressWarnings("unchecked") KafkaTemplate<String, StudentRegisteredEvent> kafka = mock(KafkaTemplate.class);
        @SuppressWarnings("unchecked") CompletableFuture<SendResult<String, StudentRegisteredEvent>> ack = mock(CompletableFuture.class);
        when(kafka.send("student-events", "42", new StudentRegisteredEvent(42L, "Mina Das", "mina@example.com", "CS"))).thenReturn(ack);
        when(ack.get(10, java.util.concurrent.TimeUnit.SECONDS)).thenReturn(null);

        var event = new StudentRegisteredEvent(42L, "Mina Das", "mina@example.com", "CS");
        new StudentEventPublisher(kafka).publish(event);

        verify(kafka).send("student-events", "42", event);
    }
}
