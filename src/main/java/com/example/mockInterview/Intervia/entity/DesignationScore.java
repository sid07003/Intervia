package com.example.mockInterview.Intervia.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "designation_scores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DesignationScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String designationName;

    @Column(nullable = false)
    private Integer score;
}
