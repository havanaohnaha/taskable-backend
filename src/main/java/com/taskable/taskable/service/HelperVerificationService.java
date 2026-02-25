package com.taskable.taskable.service;

import com.taskable.taskable.entity.HelperVerification;
import com.taskable.taskable.entity.User;
import com.taskable.taskable.repository.HelperVerificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class HelperVerificationService {

    private final HelperVerificationRepository repository;

    public HelperVerificationService(HelperVerificationRepository repository) {
        this.repository = repository;
    }

    public HelperVerification submitVerification(
            User user,
            String aadhaarUrl,
            String profilePhotoUrl
    ) {
        HelperVerification verification =
                repository.findByUser(user).orElse(new HelperVerification());

        verification.setUser(user);
        verification.setAadhaarUrl(aadhaarUrl);
        verification.setProfilePhotoUrl(profilePhotoUrl);
        verification.setStatus("PENDING");
        verification.setVerifiedAt(null);

        return repository.save(verification);
    }

    public HelperVerification approve(User user) {
        HelperVerification verification = repository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Verification not found"));

        verification.setStatus("APPROVED");
        verification.setVerifiedAt(LocalDateTime.now());

        return repository.save(verification);
    }
}
