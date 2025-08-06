package com.example.mockInterview.Intervia.kafka;

import com.example.mockInterview.Intervia.config.KafkaConfig;
import com.example.mockInterview.Intervia.dto.ProfileRankingEventDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProfileRankingProducer {

    private final KafkaTemplate<String, ProfileRankingEventDTO> kafkaTemplate;

    public ProfileRankingProducer(KafkaTemplate<String, ProfileRankingEventDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendUserToRankingQueue(Long userId) {
        ProfileRankingEventDTO event = new ProfileRankingEventDTO(userId);
        System.out.println("✅ Sending userId to Kafka: " + userId);
        kafkaTemplate.send(KafkaConfig.PROFILE_RANKING_TOPIC, event);
    }
}
