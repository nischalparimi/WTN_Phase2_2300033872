package com.wtn.agriculture.inventory.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wtn.agriculture.events.MarketplaceEvents.DomainEvent;
import com.wtn.agriculture.inventory.model.OutboxEvent;
import com.wtn.agriculture.inventory.repository.OutboxEventRepository;
import java.time.Instant;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OutboxService {
    private final OutboxEventRepository events; private final ObjectMapper mapper;
    public OutboxService(OutboxEventRepository events,ObjectMapper mapper){this.events=events;this.mapper=mapper;}
    @Transactional(propagation=Propagation.MANDATORY)
    public void enqueue(String topic,String key,DomainEvent event){try{events.save(new OutboxEvent(event.eventId(),topic,key,event.getClass().getName(),mapper.writeValueAsString(event),Instant.now()));}catch(JsonProcessingException e){throw new IllegalArgumentException("Could not serialize marketplace event.",e);}}
}
