package com.wtn.agriculture.inventory;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.wtn.agriculture.events.MarketplaceEvents.*;
import com.wtn.agriculture.inventory.api.StockRequest;
import com.wtn.agriculture.inventory.repository.InventoryStockRepository;
import com.wtn.agriculture.inventory.repository.OutboxEventRepository;
import com.wtn.agriculture.inventory.service.InventoryService;
import com.wtn.agriculture.inventory.service.OutboxPublisher;
import com.wtn.agriculture.inventory.service.ProductOwnershipClient;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:inventory-test;MODE=MySQL;DB_CLOSE_DELAY=-1","spring.datasource.driver-class-name=org.h2.Driver","spring.datasource.username=sa","spring.datasource.password=","spring.jpa.hibernate.ddl-auto=create-drop","spring.flyway.enabled=false","eureka.client.enabled=false","spring.cloud.discovery.enabled=false","spring.kafka.listener.auto-startup=false","outbox.scheduling-enabled=false","auth.jwt.secret=inventory-test-secret-has-at-least-32-bytes","auth.jwt.issuer=agriculture-marketplace-auth"})
class InventoryWorkflowTest {
    @Autowired InventoryService service;
    @Autowired InventoryStockRepository stocks;
    @Autowired OutboxEventRepository outbox;
    @Autowired OutboxPublisher publisher;
    @MockBean ProductOwnershipClient products;
    @MockBean KafkaTemplate<String,Object> kafka;

    @Test void reservationsAreIdempotentAndCannotOversell() {
        when(products.get(77)).thenReturn(new ProductOwnershipClient.ProductOwner(77L,42L));
        when(kafka.send(anyString(),anyString(),any())).thenReturn(CompletableFuture.completedFuture(null));
        service.create(new StockRequest(77L,null,5,1),42,false);
        OrderPlaced first=new OrderPlaced("order-event-1",9L,8L,List.of(new Line(77L,42L,"Beans",4,BigDecimal.ONE)),"SUCCESS",Instant.now());
        service.reserve(first); service.reserve(first);
        assertThat(service.get(77,42,false).reservedQuantity()).isEqualTo(4);
        OrderPlaced second=new OrderPlaced("order-event-2",10L,8L,List.of(new Line(77L,42L,"Beans",2,BigDecimal.ONE)),"SUCCESS",Instant.now());
        service.reserve(second);
        assertThat(service.get(77,42,false).reservedQuantity()).isEqualTo(4);
        assertThat(outbox.findAll()).extracting("topic").contains("inventory.reserved","inventory.rejected","inventory.low-stock");
        publisher.publishPending();
        verify(kafka).send(eq("inventory.rejected"),eq("10"),any(InventoryRejected.class));
        assertThat(outbox.findAll().stream().filter(e->e.getTopic().equals("inventory.reserved")).count()).isEqualTo(1);
    }

    @Test void concurrentReservationsSerializeAndDoNotOversell() throws Exception {
        when(products.get(79)).thenReturn(new ProductOwnershipClient.ProductOwner(79L,42L));
        when(kafka.send(anyString(),anyString(),any())).thenReturn(CompletableFuture.completedFuture(null));
        service.create(new StockRequest(79L,null,5,0),42,false);
        var pool=java.util.concurrent.Executors.newFixedThreadPool(2);var start=new CountDownLatch(1);
        try {
            var a=pool.submit(()->{start.await();service.reserve(new OrderPlaced("concurrent-a",91L,8L,List.of(new Line(79L,42L,"Seed",4,BigDecimal.ONE)),"SUCCESS",Instant.now()));return true;});
            var b=pool.submit(()->{start.await();service.reserve(new OrderPlaced("concurrent-b",92L,8L,List.of(new Line(79L,42L,"Seed",4,BigDecimal.ONE)),"SUCCESS",Instant.now()));return true;});
            start.countDown();a.get();b.get();
            assertThat(service.get(79,42,false).reservedQuantity()).isEqualTo(4);
            assertThat(outbox.findAll()).extracting("topic").contains("inventory.reserved","inventory.rejected");
        } finally { pool.shutdownNow(); }
    }

    @Test void releaseRestoresAvailabilityAndPaymentSuccessFulfillsReservation() {
        when(products.get(80)).thenReturn(new ProductOwnershipClient.ProductOwner(80L,42L));
        when(products.get(81)).thenReturn(new ProductOwnershipClient.ProductOwner(81L,42L));
        service.create(new StockRequest(80L,null,5,0),42,false);
        service.create(new StockRequest(81L,null,5,0),42,false);
        var failedOrder=new OrderPlaced("release-source",301L,8L,List.of(new Line(80L,42L,"Beans",2,BigDecimal.ONE)),"FAILURE",Instant.now());
        var paidOrder=new OrderPlaced("fulfill-source",302L,8L,List.of(new Line(81L,42L,"Rice",3,BigDecimal.ONE)),"SUCCESS",Instant.now());
        service.reserve(failedOrder);service.reserve(paidOrder);
        service.release(new ReleaseStock("release-event",301L,Instant.now()));
        service.fulfill(new PaymentSucceeded("paid-event",302L,8L,41L,new BigDecimal("3.00"),Instant.now()));
        var released=service.get(80L,42,false);var fulfilled=service.get(81L,42,false);
        assertThat(released.quantityOnHand()).isEqualTo(5);assertThat(released.reservedQuantity()).isZero();assertThat(released.available()).isEqualTo(5);
        assertThat(fulfilled.quantityOnHand()).isEqualTo(2);assertThat(fulfilled.reservedQuantity()).isZero();assertThat(fulfilled.available()).isEqualTo(2);
    }
}
