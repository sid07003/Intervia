package com.example.mockInterview.Intervia.controller;

import com.example.mockInterview.Intervia.dto.InterviewResponseDTO;
import com.example.mockInterview.Intervia.dto.SlotBookingRequestDTO;
import com.example.mockInterview.Intervia.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api/interview")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/request")
    public ResponseEntity<String> interviewBookingRequest(@RequestBody SlotBookingRequestDTO dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long studentId = Long.parseLong(authentication.getPrincipal().toString());
        String response = bookingService.bookInterview(dto, studentId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/response")
    public ResponseEntity<String> interviewResponse(@RequestBody InterviewResponseDTO dto,
                                                    @RequestHeader("Authorization") String authHeader) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long professionalId = Long.parseLong(authentication.getPrincipal().toString());

        String result = bookingService.respondToInterview(dto, professionalId);
        return ResponseEntity.ok(result);
    }

}
