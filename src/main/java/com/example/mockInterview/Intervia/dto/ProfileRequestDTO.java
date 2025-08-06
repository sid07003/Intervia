package com.example.mockInterview.Intervia.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProfileRequestDTO {
    private String name;
    private String bio;
    private List<String> skills;
    private List<String> targetRoles;
    private String companyName;
    private String designation;
    private Integer experience;
    private List<AvailabilityDTO> availability;
}
