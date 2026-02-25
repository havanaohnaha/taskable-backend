package com.taskable.taskable.controller;

import com.taskable.taskable.entity.User;
import com.taskable.taskable.repository.UserRepository;
import com.taskable.taskable.service.HelperVerificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/helper/verification")
public class HelperVerificationController {

    private final HelperVerificationService service;
    private final UserRepository userRepository;

    public HelperVerificationController(
            HelperVerificationService service,
            UserRepository userRepository
    ) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @PostMapping("/{userId}")
    public String submitVerification(
            @PathVariable Long userId,
            @RequestParam String aadhaarUrl,
            @RequestParam String profilePhotoUrl
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        service.submitVerification(user, aadhaarUrl, profilePhotoUrl);

        return "Verification submitted successfully";
    }
}
