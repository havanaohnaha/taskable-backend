package com.taskable.taskable.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Task task;

    @ManyToOne
    private User tasker;

    @ManyToOne
    private User helper;

    private double amount;
    private double platformFee;
    private double helperAmount;

    private String status; // PAID

    private LocalDateTime createdAt = LocalDateTime.now();
}
