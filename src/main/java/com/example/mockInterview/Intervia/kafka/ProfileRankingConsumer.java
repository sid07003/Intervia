package com.example.mockInterview.Intervia.kafka;

import com.example.mockInterview.Intervia.dto.ProfileRankingEventDTO;
import com.example.mockInterview.Intervia.entity.ProfessionalRanking;
import com.example.mockInterview.Intervia.entity.Profiles;
import com.example.mockInterview.Intervia.repository.CompanyScoreRepository;
import com.example.mockInterview.Intervia.repository.DesignationScoreRepository;
import com.example.mockInterview.Intervia.repository.ProfileRepository;
import com.example.mockInterview.Intervia.repository.ProfessionalRankingRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Component
public class ProfileRankingConsumer {

    private final ProfileRepository profileRepository;
    private final ProfessionalRankingRepository rankingRepository;
    private final CompanyScoreRepository companyScoreRepository;
    private final DesignationScoreRepository designationScoreRepository;

    @KafkaListener(topics = "profile-ranking-topic", groupId = "intervia-consumer-group")
    public void consume(ProfileRankingEventDTO event) {
        Long userId = event.getUserId();
        System.out.println("Received ProfileRankingEvent: " + userId);

        profileRepository.findById(userId).ifPresent(profile -> {
            double score = evaluateScore(profile);

            ProfessionalRanking ranking = rankingRepository.findByUserId(userId)
                    .orElse(ProfessionalRanking.builder()
                            .userId(userId)
                            .build());

            ranking.setScore(score);
            ranking.setLastEvaluatedAt(LocalDateTime.now());

            rankingRepository.save(ranking);

            System.out.println("Ranking updated: " + score);
        });
    }

    private double evaluateScore(Profiles profile) {
        final int[] companyScore = {0};
        final int[] designationScore = {0};
        int experienceScore = 0;

        // Get company score
        if (profile.getCompanyName() != null) {
            companyScoreRepository.findByCompanyNameIgnoreCase(profile.getCompanyName())
                    .ifPresent(company -> companyScore[0] = company.getScore());
        }

        // Get designation score
        if (profile.getDesignation() != null) {
            designationScoreRepository.findByDesignationNameIgnoreCase(profile.getDesignation())
                    .ifPresent(designation -> designationScore[0] = designation.getScore());
        }

        // Get experience score (e.g., max 20)
        if (profile.getExperience() != null) {
            experienceScore = Math.min(profile.getExperience(), 20); // Customize logic as needed
        }

        return (companyScore[0] * designationScore[0]) + experienceScore;
    }


}
