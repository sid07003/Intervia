package com.example.mockInterview.Intervia.config;

import com.example.mockInterview.Intervia.dto.ProfileRankingEventDTO;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {
    public static final String PROFILE_RANKING_TOPIC = "profile-ranking-topic";

    @Bean
    public NewTopic createProfileRankingTopic() {
        return new NewTopic(PROFILE_RANKING_TOPIC, 1, (short) 1);
    }

    @Bean
    public ProducerFactory<String, ProfileRankingEventDTO> producerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092"); // or your broker URL
        configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class); // Serialize object to JSON
        return new DefaultKafkaProducerFactory<>(configProps);
    }

    @Bean
    public KafkaTemplate<String, ProfileRankingEventDTO> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}
