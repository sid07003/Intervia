package com.example.mockInterview.Intervia.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "slots_booking")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SlotsBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who booked the slot
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Users student;

    // Professional with whom the slot is booked
    @ManyToOne
    @JoinColumn(name = "professional_id", nullable = false)
    private Users professional;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(nullable = false)
    private String status; // e.g., "PENDING", "CONFIRMED", "CANCELLED", "COMPLETED"

    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resumes resume;  // Resume entity

    private String meetingUrl;

    @Column(columnDefinition = "TEXT")
    private String feedback;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
