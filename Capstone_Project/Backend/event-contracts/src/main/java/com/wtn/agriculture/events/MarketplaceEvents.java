package com.wtn.agriculture.events;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public final class MarketplaceEvents {
    private MarketplaceEvents() {}
    public interface DomainEvent { String eventId(); }
    public record Line(Long productId, Long farmerId, String productName, int quantity, BigDecimal unitPrice) {}
    public record OrderPlaced(String eventId, Long orderId, Long userId, List<Line> lines, String sandboxOutcome, Instant occurredAt) implements DomainEvent {}
    public record InventoryReserved(String eventId, Long orderId, Long userId, List<Line> lines, String reservationId, Instant occurredAt) implements DomainEvent {}
    public record InventoryRejected(String eventId, Long orderId, Long userId, String reason, Instant occurredAt) implements DomainEvent {}
    public record ReleaseStock(String eventId, Long orderId, Instant occurredAt) implements DomainEvent {}
    public record PaymentRequested(String eventId, Long orderId, Long userId, BigDecimal amount, String sandboxOutcome, Instant occurredAt) implements DomainEvent {}
    public record PaymentSucceeded(String eventId, Long orderId, Long userId, Long paymentId, BigDecimal amount, Instant occurredAt) implements DomainEvent {}
    public record PaymentFailed(String eventId, Long orderId, Long userId, Long paymentId, String reason, Instant occurredAt) implements DomainEvent {}
    public record OrderStatusChanged(String eventId, Long orderId, Long userId, String status, String message, Instant occurredAt) implements DomainEvent {}
    public record LowStockAlert(String eventId, Long productId, Long farmerId, int available, int threshold, Instant occurredAt) implements DomainEvent {}
}
