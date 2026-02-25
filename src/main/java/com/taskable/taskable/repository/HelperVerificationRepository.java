package com.taskable.taskable.repository;

import com.taskable.taskable.entity.HelperVerification;
import com.taskable.taskable.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HelperVerificationRepository extends JpaRepository<HelperVerification, Long> {
    Optional<HelperVerification> findByUser(User user);
}
