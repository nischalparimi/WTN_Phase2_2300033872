package com.wtn.agriculture.order;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.wtn.agriculture.events.MarketplaceEvents.*;
import com.wtn.agriculture.order.api.*;
import com.wtn.agriculture.order.api.OrderDtos.CatalogItem;
import com.wtn.agriculture.order.repository.*;
import com.wtn.agriculture.order.service.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:order-test;MODE=MySQL;DB_CLOSE_DELAY=-1","spring.datasource.driver-class-name=org.h2.Driver","spring.datasource.username=sa","spring.datasource.password=","spring.jpa.hibernate.ddl-auto=create-drop","spring.flyway.enabled=false","eureka.client.enabled=false","spring.kafka.listener.auto-startup=false","outbox.scheduling-enabled=false","auth.jwt.secret=order-test-secret-has-at-least-32-bytes","auth.jwt.issuer=agriculture-marketplace-auth"})
class OrderSagaTest {
    @Autowired OrderWorkflowService service;
    @Autowired CustomerOrderRepository orders;
    @Autowired CartItemRepository carts;
    @Autowired OutboxEventRepository outbox;
    @Autowired OutboxPublisher publisher;
    @MockBean ProductClient products;
    @MockBean KafkaTemplate<String,Object> kafka;

    @Test void checkoutReservesThenCompletesSuccessfulSandboxPayment() {
        when(products.get(31)).thenReturn(new CatalogItem(31L,55L,"Apples",new BigDecimal("3.25")));
        when(kafka.send(anyString(),anyString(),any())).thenReturn(CompletableFuture.completedFuture(null));
        service.add(80,new CartItemRequest(31L,2));var placed=service.checkout(80,new CheckoutRequest("SUCCESS"));
        assertThat(placed.status()).isEqualTo("RESERVING");assertThat(placed.total()).isEqualByComparingTo("6.50");assertThat(carts.findAllByUserIdOrderById(80L)).isEmpty();
        assertThat(outbox.findAll()).extracting("topic").contains("orders.placed");
        service.reserved(new InventoryReserved("reserved-1",placed.id(),80L,List.of(new Line(31L,55L,"Apples",2,new BigDecimal("3.25"))),"r1",Instant.now()));
        service.paid(new PaymentSucceeded("paid-1",placed.id(),80L,1L,new BigDecimal("6.50"),Instant.now()));
        assertThat(service.get(placed.id(),80,false).status()).isEqualTo("PAID");
        publisher.publishPending();
        verify(kafka).send(eq("orders.placed"),eq(placed.id().toString()),any(OrderPlaced.class));
        verify(kafka).send(eq("payments.requested"),eq(placed.id().toString()),any(PaymentRequested.class));
    }

    @Test void failedSandboxPaymentRequestsStockRelease() {
        when(products.get(32)).thenReturn(new CatalogItem(32L,56L,"Pears",new BigDecimal("4.00")));
        when(kafka.send(anyString(),anyString(),any())).thenReturn(CompletableFuture.completedFuture(null));
        service.add(81,new CartItemRequest(32L,1));var o=service.checkout(81,new CheckoutRequest("FAILURE"));
        service.reserved(new InventoryReserved("reserved-2",o.id(),81L,List.of(new Line(32L,56L,"Pears",1,new BigDecimal("4.00"))),"r2",Instant.now()));
        service.failed(new PaymentFailed("failed-2",o.id(),81L,2L,"Sandbox failure",Instant.now()));
        assertThat(service.get(o.id(),81,false).status()).isEqualTo("PAYMENT_FAILED");
        assertThat(outbox.findAll()).extracting("topic").contains("inventory.release","orders.status");
        publisher.publishPending();
        verify(kafka).send(eq("inventory.release"),eq(o.id().toString()),any(ReleaseStock.class));
    }
}
