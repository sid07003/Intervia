package com.example.mockInterview.Intervia.service;

import com.example.mockInterview.Intervia.dto.InterviewResponseDTO;
import com.example.mockInterview.Intervia.dto.SlotBookingRequestDTO;
import com.example.mockInterview.Intervia.entity.SlotsBooking;
import com.example.mockInterview.Intervia.entity.Users;
import com.example.mockInterview.Intervia.repository.SlotsBookingRepository;
import com.example.mockInterview.Intervia.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final SlotsBookingRepository slotsBookingRepository;
    private final UserRepository userRepository;

    public String bookInterview(SlotBookingRequestDTO dto, Long studentId) {
        Users student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Users professional = userRepository.findById(dto.getProfessionalId())
                .orElseThrow(() -> new RuntimeException("Professional not found"));

        SlotsBooking booking = SlotsBooking.builder()
                .student(student)
                .professional(professional)
                .date(dto.getDate())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .status(dto.getStatus() != null ? dto.getStatus() : "PENDING")
                .build();

        slotsBookingRepository.save(booking);
        return "Interview slot requested successfully";
    }

    public String respondToInterview(InterviewResponseDTO dto, Long professionalId) {
        Optional<SlotsBooking> optionalBooking = slotsBookingRepository
                .findByStudentIdAndProfessionalId(dto.getStudentId(), professionalId);

        if (optionalBooking.isEmpty()) {
            throw new RuntimeException("No booking found for given student and professional.");
        }

        SlotsBooking booking = optionalBooking.get();

        if (dto.isAccepted()) {
            booking.setStatus("accepted");
            booking.setFeedback(null); // Clear any previous feedback
        } else {
            if (dto.getFeedback() == null || dto.getFeedback().isBlank()) {
                throw new IllegalArgumentException("Feedback is required when rejecting an interview.");
            }
            booking.setStatus("cancelled");
            booking.setFeedback(dto.getFeedback());
        }

        booking.setUpdatedAt(LocalDateTime.now());
        slotsBookingRepository.save(booking);

        return "Interview " + (dto.isAccepted() ? "accepted" : "cancelled") + " successfully.";
    }

}