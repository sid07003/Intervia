package com.example.mockInterview.Intervia.service;

import com.example.mockInterview.Intervia.dto.AvailabilityDTO;
import com.example.mockInterview.Intervia.entity.ProfessionalsAvailability;
import com.example.mockInterview.Intervia.entity.Users;
import com.example.mockInterview.Intervia.repository.ProfessionalAvailabilityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvailabilityService {

    private final ProfessionalAvailabilityRepository availabilityRepository;

    public void createDefaultAvailabilityForProfessional(Users professional) {
        List<String> daysOfWeek = Arrays.asList(
                "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"
        );

        for (String day : daysOfWeek) {
            ProfessionalsAvailability availability = ProfessionalsAvailability.builder()
                    .professional(professional) // ✅ Set Users entity, not ID
                    .dayInWeek(day)
                    .startTime(null)
                    .endTime(null)
                    .build();

            availabilityRepository.save(availability);
        }
    }

    public void createAvailabilityFromDTO(List<AvailabilityDTO> availabilityDTOs, Users professional) {
        // Delete existing records for this user
        availabilityRepository.deleteByProfessional(professional);

        for (AvailabilityDTO dto : availabilityDTOs) {
            ProfessionalsAvailability availability = ProfessionalsAvailability.builder()
                    .professional(professional)
                    .dayInWeek(dto.getDay().toUpperCase())
                    .startTime(LocalTime.of(dto.getStartTime().getHours(), dto.getStartTime().getMinutes()))
                    .endTime(LocalTime.of(dto.getEndTime().getHours(), dto.getEndTime().getMinutes()))
                    .build();
            availabilityRepository.save(availability);
        }
    }
}
