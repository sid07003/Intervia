package com.example.mockInterview.Intervia.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InterviewResponseDTO {
    private boolean accepted;
    private Long studentId;
    private String feedback; // Optional
}
