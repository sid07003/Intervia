package com.example.mockInterview.Intervia.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "professionals_availability")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfessionalsAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Each availability is linked to a professional (a User with role "PROFESSIONAL")
    @ManyToOne
    @JoinColumn(name = "professional_id", referencedColumnName = "id", nullable = false)
    private Users professional;

    @Column(name = "day_in_week", nullable = false)
    private String dayInWeek; // e.g., "MONDAY", "TUESDAY"...

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column(name = "end_time")
    private LocalTime endTime;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
