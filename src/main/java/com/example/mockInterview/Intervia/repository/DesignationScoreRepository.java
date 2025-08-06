package com.example.mockInterview.Intervia.repository;

import com.example.mockInterview.Intervia.entity.DesignationScore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DesignationScoreRepository extends JpaRepository<DesignationScore, Long> {
    Optional<DesignationScore> findByDesignationNameIgnoreCase(String designationName);
}
