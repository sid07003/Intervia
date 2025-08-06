package com.example.mockInterview.Intervia.repository;

import com.example.mockInterview.Intervia.entity.ProfessionalRanking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfessionalRankingRepository extends JpaRepository<ProfessionalRanking, Long> {
    Optional<ProfessionalRanking> findByUserId(Long userId);
}
