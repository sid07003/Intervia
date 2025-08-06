package com.example.mockInterview.Intervia.controller;
import com.example.mockInterview.Intervia.dto.ProfileRequestDTO;
import com.example.mockInterview.Intervia.dto.ProfileResponseDTO;
import com.example.mockInterview.Intervia.service.ProfileService;
import com.example.mockInterview.Intervia.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final JwtUtil jwtUtil;
    private final ProfileService profileService;

    @PostMapping("/update")
    public ProfileResponseDTO updateProfile(@RequestBody ProfileRequestDTO request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long userId = Long.parseLong(authentication.getPrincipal().toString());  // assuming you set userId as principal

        return profileService.updateProfile(userId, request);
    }
}
