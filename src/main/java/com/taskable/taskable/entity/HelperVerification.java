package com.taskable.taskable.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HelperVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private User user;

    private String aadhaarUrl;
    private String profilePhotoUrl;

    private String status; // PENDING, VERIFIED, REJECTED

    private LocalDateTime verifiedAt;
}
