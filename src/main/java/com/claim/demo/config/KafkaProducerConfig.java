
package com.claim.demo.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import com.claim.demo.dto.NotificationDTO;
import com.claim.demo.dto.ClaimStatusUpdateMessage;

@Configuration
public class KafkaProducerConfig {

    private Map<String, Object> producerConfig() {
        Map<String, Object> config = new HashMap<>();

        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        return config;
    }

    @Bean
    public KafkaTemplate<String, NotificationDTO> notificationKafkaTemplate() {
        ProducerFactory<String, NotificationDTO> factory =
                new DefaultKafkaProducerFactory<>(producerConfig());

        return new KafkaTemplate<>(factory);
    }

    @Bean
    public KafkaTemplate<String, ClaimStatusUpdateMessage> claimStatusKafkaTemplate() {
        ProducerFactory<String, ClaimStatusUpdateMessage> factory =
                new DefaultKafkaProducerFactory<>(producerConfig());

        return new KafkaTemplate<>(factory);
    }
}
