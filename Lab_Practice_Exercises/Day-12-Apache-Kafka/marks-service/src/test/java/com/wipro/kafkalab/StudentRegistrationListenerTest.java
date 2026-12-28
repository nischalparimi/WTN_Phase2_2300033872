package com.wipro.kafkalab;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StudentRegistrationListenerTest {
    @Test
    void recordsStudentRegistrationForMarksService() {
        var listener = new StudentRegistrationListener();
        var event = new StudentRegisteredEvent(42L, "Mina Das", "mina@example.com", "CS");

        listener.onStudentRegistered(event);

        assertThat(listener.receivedEvents()).containsExactly(event);
    }
}
