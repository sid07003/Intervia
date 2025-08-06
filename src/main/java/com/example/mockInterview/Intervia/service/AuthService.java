package com.example.mockInterview.Intervia.service;

import com.example.mockInterview.Intervia.dto.LoginRequestDTO;
import com.example.mockInterview.Intervia.dto.SignupRequestDTO;
import com.example.mockInterview.Intervia.dto.AuthResponseDTO;
import com.example.mockInterview.Intervia.entity.ProfessionalsAvailability;
import com.example.mockInterview.Intervia.entity.Users;
import com.example.mockInterview.Intervia.exceptions.CustomException;
import com.example.mockInterview.Intervia.repository.ProfessionalAvailabilityRepository;
import com.example.mockInterview.Intervia.repository.UserRepository;
import com.example.mockInterview.Intervia.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.example.mockInterview.Intervia.entity.ProfessionalRanking;
import com.example.mockInterview.Intervia.repository.ProfessionalRankingRepository;
import org.springframework.stereotype.Service;
import com.example.mockInterview.Intervia.service.AvailabilityService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuthService {
    @Autowired
    private AvailabilityService availabilityService;
    @Autowired
    private ProfessionalAvailabilityRepository availabilityRepository;
    @Autowired
    private ProfessionalRankingRepository rankingRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponseDTO signup(SignupRequestDTO request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new CustomException("Email already registered");
        }

        Users newUser = new Users();
        newUser.setEmail(request.getEmail());
        newUser.setPassword(new BCryptPasswordEncoder().encode(request.getPassword()));
        newUser.setRole(request.getRole());

        Users saved = userRepository.save(newUser);

        if ("Professional".equalsIgnoreCase(saved.getRole())) {
            ProfessionalRanking initialRank = ProfessionalRanking.builder()
                    .userId(saved.getId())
                    .score(0.0)  // Worst possible rank
                    .lastEvaluatedAt(LocalDateTime.now())
                    .build();

            rankingRepository.save(initialRank);
        }

        if ("Professional".equalsIgnoreCase(saved.getRole())) {
            availabilityService.createDefaultAvailabilityForProfessional(saved);
        }


        String token = jwtUtil.generateToken(saved);

        return new AuthResponseDTO(saved.getId(), token);
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        Users user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new CustomException("Invalid email or password"));

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new CustomException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user);

        return new AuthResponseDTO(user.getId(), token);
    }
}
