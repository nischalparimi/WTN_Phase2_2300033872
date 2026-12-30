package com.wtn.agriculture.inventory.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wtn.agriculture.inventory.model.OutboxEvent;
import com.wtn.agriculture.inventory.repository.OutboxEventRepository;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OutboxPublisher {
    private static final String EVENT_PACKAGE="com.wtn.agriculture.events.MarketplaceEvents$";
    private final OutboxEventRepository events; private final KafkaTemplate<String,Object> kafka; private final ObjectMapper mapper;
    public OutboxPublisher(OutboxEventRepository events,KafkaTemplate<String,Object> kafka,ObjectMapper mapper){this.events=events;this.kafka=kafka;this.mapper=mapper;}
    @Scheduled(fixedDelayString="${outbox.poll-delay-ms:500}")
    @Transactional
    public void publishPending(){Instant now=Instant.now();for(OutboxEvent event:events.findTop50ByPublishedAtIsNullAndNextAttemptAtLessThanEqualOrderByCreatedAtAsc(now)){try{if(!event.getEventType().startsWith(EVENT_PACKAGE))throw new IllegalStateException("Outbox event type is outside the marketplace contract.");Class<?> type=Class.forName(event.getEventType());Object payload=mapper.readValue(event.getPayload(),type);kafka.send(event.getTopic(),event.getMessageKey(),payload).get(10,TimeUnit.SECONDS);event.published(Instant.now());}catch(Exception failure){event.retry(Instant.now(),failure);}}}
}
