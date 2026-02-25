package com.taskable.taskable.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasker_profiles")
public class TaskerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phone;
    private String address;
    private String city;

    private boolean profileCompleted;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
