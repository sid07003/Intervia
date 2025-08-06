package com.example.mockInterview.Intervia.repository;

import com.example.mockInterview.Intervia.entity.SlotsBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SlotsBookingRepository extends JpaRepository<SlotsBooking, Long> {
    Optional<SlotsBooking> findByStudentIdAndProfessionalId(Long studentId, Long professionalId);
}
