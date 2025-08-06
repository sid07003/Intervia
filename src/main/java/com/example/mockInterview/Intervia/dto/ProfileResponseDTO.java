package com.example.mockInterview.Intervia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponseDTO {
    private Long id;
    private Long userId;
    private String name;
    private String bio;
    private List<String> skills;
    private List<String> targetRoles;
    private String companyName;
    private String designation;
    private Integer experience;
    private Integer profileCompletedPercentage;
}
