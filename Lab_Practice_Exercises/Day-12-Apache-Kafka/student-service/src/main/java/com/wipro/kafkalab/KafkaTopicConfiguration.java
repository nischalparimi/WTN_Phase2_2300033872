package com.wipro.kafkalab;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
class KafkaTopicConfiguration {
    @Bean
    NewTopic studentEventsTopic() {
        return TopicBuilder.name(StudentEventPublisher.TOPIC).partitions(1).replicas(1).build();
    }
}
