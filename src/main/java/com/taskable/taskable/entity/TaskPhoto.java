package com.taskable.taskable.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "task_photos")
public class TaskPhoto {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne
        private Task task;

        @ManyToOne
        private User helper;

    @ManyToOne
    @JoinColumn(name="uploaded_by")
    private User uploadedBy;

        private String type; // BEFORE or AFTER
        private String imageUrl;

        private LocalDateTime uploadedAt = LocalDateTime.now();
    }