package com.example.mockInterview.Intervia.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "company_scores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String companyName;

    @Column(nullable = false)
    private Integer score;
}
