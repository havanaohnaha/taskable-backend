package com.taskable.taskable.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    // LOW, MEDIUM, HIGH
    private String urgency;

    @Column(nullable = false)
    private boolean paid = false;

    // When work is supposed to be done
    private LocalDateTime workDateTime;

    // Bidding automatically closes 6 hours before workDateTime
    private LocalDateTime biddingCloseTime;

    private boolean biddingClosed = false;

    // Task status
    // OPEN, ASSIGNED, IN_PROGRESS, COMPLETED
    private String status;

    @ManyToOne
    @JoinColumn(name = "tasker_id", nullable = false)
    private User tasker;
    @ManyToOne
    @JoinColumn(name = "assigned_helper_id")
    private User assignedHelper;


}

