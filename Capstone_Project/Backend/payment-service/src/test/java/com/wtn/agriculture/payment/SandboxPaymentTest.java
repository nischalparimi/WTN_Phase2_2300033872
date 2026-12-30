package com.wtn.agriculture.payment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.wtn.agriculture.events.MarketplaceEvents.*;
import com.wtn.agriculture.payment.repository.OutboxEventRepository;
import com.wtn.agriculture.payment.repository.ProcessedEventRepository;
import com.wtn.agriculture.payment.repository.SandboxPaymentRepository;
import com.wtn.agriculture.payment.service.OutboxPublisher;
import com.wtn.agriculture.payment.service.SandboxPaymentService;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:payment-test;MODE=MySQL;DB_CLOSE_DELAY=-1","spring.datasource.driver-class-name=org.h2.Driver","spring.datasource.username=sa","spring.datasource.password=","spring.jpa.hibernate.ddl-auto=create-drop","spring.flyway.enabled=false","eureka.client.enabled=false","spring.kafka.listener.auto-startup=false","outbox.scheduling-enabled=false","auth.jwt.secret=payment-test-secret-has-at-least-32-bytes","auth.jwt.issuer=agriculture-marketplace-auth"})
class SandboxPaymentTest {
    @Autowired SandboxPaymentService service;
    @Autowired SandboxPaymentRepository payments;
    @Autowired OutboxEventRepository outbox;
    @Autowired ProcessedEventRepository processed;
    @Autowired OutboxPublisher publisher;
    @MockBean KafkaTemplate<String,Object> kafka;

    @BeforeEach void clearRows(){outbox.deleteAll();processed.deleteAll();payments.deleteAll();reset(kafka);}

    @Test void createsSandboxSuccessIdempotentlyAndPublisherRecoversAfterFailure() {
        when(kafka.send(anyString(),anyString(),any())).thenReturn(
                CompletableFuture.failedFuture(new IllegalStateException("broker temporarily unavailable")),
                CompletableFuture.completedFuture(null));
        var event=new PaymentRequested("request-1",500L,90L,new BigDecimal("12.40"),"SUCCESS",Instant.now());
        service.process(event);service.process(event);
        var payment=payments.findByOrderId(500L).orElseThrow();
        assertThat(payment.getStatus()).isEqualTo("SUCCEEDED");assertThat(payment.getAmount()).isEqualByComparingTo("12.40");assertThat(payment.getSandboxReference()).startsWith("SANDBOX-");
        assertThat(outbox.findAll()).hasSize(1);
        publisher.publishPending();
        var pending=outbox.findAll().getFirst();assertThat(pending.getAttempts()).isEqualTo(1);assertThat(pending.getPublishedAt()).isNull();assertThat(pending.getLastError()).contains("broker temporarily unavailable");
        pending.retry(Instant.now().minusSeconds(10),new IllegalStateException("make retry due for deterministic test"));outbox.saveAndFlush(pending);
        publisher.publishPending();
        assertThat(outbox.findAll().getFirst().getPublishedAt()).isNotNull();
        verify(kafka,times(2)).send(eq("payments.succeeded"),eq("500"),any(PaymentSucceeded.class));
    }

    @Test void configuredFailurePersistsFailedPaymentAndOutboxEvent() {
        var event=new PaymentRequested("request-2",501L,91L,new BigDecimal("8.00"),"FAILURE",Instant.now());
        service.process(event);
        assertThat(payments.findByOrderId(501L).orElseThrow().getStatus()).isEqualTo("FAILED");
        assertThat(outbox.findAll()).extracting("topic").contains("payments.failed");
    }
}
