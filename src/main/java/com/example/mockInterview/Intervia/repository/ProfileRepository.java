package com.example.mockInterview.Intervia.repository;

import com.example.mockInterview.Intervia.entity.Profiles;
import com.example.mockInterview.Intervia.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profiles, Long> {
    Optional<Profiles> findByUser(Users user);
}
