package com.example.mockInterview.Intervia.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AuthResponseDTO {
    private Long userId;
    private String token;

    public AuthResponseDTO(Long userId, String token) {
        this.userId = userId;
        this.token = token;
    }
    // Getters
}
