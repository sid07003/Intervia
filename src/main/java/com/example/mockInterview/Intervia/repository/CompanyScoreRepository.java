package com.example.mockInterview.Intervia.repository;

import com.example.mockInterview.Intervia.entity.CompanyScore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyScoreRepository extends JpaRepository<CompanyScore, Long> {
    Optional<CompanyScore> findByCompanyNameIgnoreCase(String companyName);
}
