package com.example.mockInterview.Intervia.service;
import java.util.*;
import com.example.mockInterview.Intervia.dto.ProfileRequestDTO;
import com.example.mockInterview.Intervia.dto.ProfileResponseDTO;
import com.example.mockInterview.Intervia.entity.Profiles;
import com.example.mockInterview.Intervia.entity.Users;
import com.example.mockInterview.Intervia.exceptions.CustomException;
import com.example.mockInterview.Intervia.kafka.ProfileRankingProducer;
import com.example.mockInterview.Intervia.repository.ProfileRepository;
import com.example.mockInterview.Intervia.repository.UserRepository;
import com.example.mockInterview.Intervia.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    @Autowired
    private ProfileRankingProducer profileRankingProducer;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AvailabilityService availabilityService;

    public ProfileResponseDTO updateProfile(Long userId, ProfileRequestDTO request) {
        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new CustomException("User not found"));

        String role = user.getRole(); // "student" or "professional"
        Profiles profile = profileRepository.findByUser(user).orElse(new Profiles());
        profile.setUser(user);

        if ("student".equalsIgnoreCase(role)) {
            if (request.getCompanyName() != null || request.getDesignation() != null || request.getExperience() != null || request.getAvailability() != null) {
                throw new CustomException("Students cannot have companyName, designation, timeslots or experience.");
            }
        } else if ("professional".equalsIgnoreCase(role)) {
            if (request.getSkills() != null || request.getTargetRoles() != null || request.getBio() != null) {
                throw new CustomException("Professionals cannot have skills, target roles, or bio.");
            }

            if (request.getAvailability() != null && !request.getAvailability().isEmpty()) {
                availabilityService.createAvailabilityFromDTO(request.getAvailability(), user);
            }
        }

        if (request.getName() != null) {
            if (profile.getName() == null || profile.getName().isEmpty()) {
                profile.setName(request.getName());
            } else if (!profile.getName().equals(request.getName())) {
                throw new CustomException("Name is already set and cannot be changed.");
            }
        }

        if (request.getBio() != null) {
            profile.setBio(request.getBio());
        }

        if (request.getSkills() != null) {
            List<String> newSkills = request.getSkills();
            List<String> existingSkills = profile.getSkills() != null ? profile.getSkills() : new ArrayList<>();
            if (!areListsEqual(existingSkills, newSkills)) {
                profile.setSkills(newSkills);
            }
        }

        if (request.getTargetRoles() != null) {
            List<String> newRoles = request.getTargetRoles();
            List<String> existingRoles = profile.getTargetRoles() != null ? profile.getTargetRoles() : new ArrayList<>();
            if (!areListsEqual(existingRoles, newRoles)) {
                profile.setTargetRoles(newRoles);
            }
        }

        if (request.getCompanyName() != null) {
            profile.setCompanyName(request.getCompanyName());
        }
        if (request.getDesignation() != null) {
            profile.setDesignation(request.getDesignation());
        }
        if (request.getExperience() != null) {
            profile.setExperience(request.getExperience());
        }

        int completion = calculateProfileCompletion(profile, role);
        profile.setProfileCompletedPercent(completion);

        Profiles updatedProfile = profileRepository.save(profile);
        profileRankingProducer.sendUserToRankingQueue(user.getId());

        ProfileResponseDTO response = new ProfileResponseDTO();
        response.setId(updatedProfile.getId());
        response.setUserId(user.getId());
        response.setName(updatedProfile.getName());
        response.setBio(updatedProfile.getBio());
        response.setSkills(updatedProfile.getSkills());
        response.setTargetRoles(updatedProfile.getTargetRoles());
        response.setCompanyName(updatedProfile.getCompanyName());
        response.setDesignation(updatedProfile.getDesignation());
        response.setExperience(updatedProfile.getExperience());
        response.setProfileCompletedPercentage(updatedProfile.getProfileCompletedPercent());

        return response;
    }

    private int calculateProfileCompletion(Profiles profile, String role) {
        int filled = 0;
        int total = 0;

        if ("student".equalsIgnoreCase(role)) {
            total = 4;
            if (profile.getName() != null) filled++;
            if (profile.getBio() != null) filled++;
            if (profile.getSkills() != null && !profile.getSkills().isEmpty()) filled++;
            if (profile.getTargetRoles() != null && !profile.getTargetRoles().isEmpty()) filled++;
        } else if ("professional".equalsIgnoreCase(role)) {
            total = 4;
            if (profile.getName() != null) filled++;
            if (profile.getCompanyName() != null) filled++;
            if (profile.getDesignation() != null) filled++;
            if (profile.getExperience() != null) filled++;
        }

        return (int) ((double) filled / total * 100);
    }

    private boolean areListsEqual(List<String> list1, List<String> list2) {
        return new HashSet<>(list1).equals(new HashSet<>(list2));
    }
}