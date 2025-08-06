package com.example.mockInterview.Intervia.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AvailabilityDTO {
    private String day;
    private TimeDTO startTime;
    private TimeDTO endTime;
}
