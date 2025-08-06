package com.example.mockInterview.Intervia.repository;

import com.example.mockInterview.Intervia.entity.ProfessionalsAvailability;
import com.example.mockInterview.Intervia.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ProfessionalAvailabilityRepository extends JpaRepository<ProfessionalsAvailability, Long> {
    List<ProfessionalsAvailability> findByProfessional(Users professional);

    @Modifying
    @Transactional
    void deleteByProfessional(Users professional);
}
