package com.wtn.agriculture.inventory.config;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.backoff.FixedBackOff;
@Configuration public class KafkaConfiguration {
 @Bean DefaultErrorHandler inventoryKafkaErrorHandler(KafkaTemplate<Object,Object> template){return new DefaultErrorHandler(new DeadLetterPublishingRecoverer(template),new FixedBackOff(1000L,3));}
 @Bean ConcurrentKafkaListenerContainerFactory<Object,Object> kafkaListenerContainerFactory(ConsumerFactory<Object,Object> consumerFactory,DefaultErrorHandler inventoryKafkaErrorHandler,@Value("${spring.kafka.listener.auto-startup:true}")boolean autoStartup){var f=new ConcurrentKafkaListenerContainerFactory<Object,Object>();f.setConsumerFactory(consumerFactory);f.setCommonErrorHandler(inventoryKafkaErrorHandler);f.setAutoStartup(autoStartup);return f;}
}
