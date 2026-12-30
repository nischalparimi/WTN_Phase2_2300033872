package com.wtn.agriculture.inventory.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import java.time.Instant;
import java.sql.Types;

@Entity
@Table(name = "event_outbox")
public class OutboxEvent {
    @Id @Column(name = "event_id", length = 64) private String eventId;
    @Column(nullable = false, length = 128) private String topic;
    @Column(name = "message_key", nullable = false, length = 128) private String messageKey;
    @Column(name = "event_type", nullable = false, length = 255) private String eventType;
    @JdbcTypeCode(Types.LONGVARCHAR) @Column(nullable = false, columnDefinition = "LONGTEXT") private String payload;
    @Column(nullable = false) private int attempts;
    @Column(name = "next_attempt_at", nullable = false) private Instant nextAttemptAt;
    @Column(name = "created_at", nullable = false) private Instant createdAt;
    @Column(name = "published_at") private Instant publishedAt;
    @Column(name = "last_error", length = 512) private String lastError;
    protected OutboxEvent() {}
    public OutboxEvent(String eventId, String topic, String messageKey, String eventType, String payload, Instant now) { this.eventId=eventId;this.topic=topic;this.messageKey=messageKey;this.eventType=eventType;this.payload=payload;this.createdAt=now;this.nextAttemptAt=now; }
    public void published(Instant now) { publishedAt=now;lastError=null; }
    public void retry(Instant now, Throwable failure) { attempts++;long delay=Math.min(60,1L << Math.min(attempts-1,6));nextAttemptAt=now.plusSeconds(delay);String message=failure.getMessage()==null?failure.getClass().getSimpleName():failure.getMessage();lastError=message.substring(0,Math.min(512,message.length())); }
    public String getEventId(){return eventId;} public String getTopic(){return topic;} public String getMessageKey(){return messageKey;} public String getEventType(){return eventType;} public String getPayload(){return payload;} public int getAttempts(){return attempts;} public Instant getNextAttemptAt(){return nextAttemptAt;} public Instant getPublishedAt(){return publishedAt;} public String getLastError(){return lastError;}
}
