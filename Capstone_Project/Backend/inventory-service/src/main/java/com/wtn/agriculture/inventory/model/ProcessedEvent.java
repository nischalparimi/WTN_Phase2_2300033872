package com.wtn.agriculture.inventory.model;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="processed_events") public class ProcessedEvent {@Id @Column(name="event_id",length=64)private String eventId;@Column(nullable=false)private Instant processedAt;protected ProcessedEvent(){}public ProcessedEvent(String eventId){this.eventId=eventId;processedAt=Instant.now();}}
