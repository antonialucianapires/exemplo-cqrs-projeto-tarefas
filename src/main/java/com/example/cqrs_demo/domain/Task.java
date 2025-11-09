package com.example.cqrs_demo.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tasks")
@Getter
@NoArgsConstructor
public class Task {

    @Id
    private UUID id;
    @Column(nullable = false)
    private String title;
    @Column(length = 1000)
    private String description;
    @Column(nullable = false)
    private boolean completed;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public Task(String title, String description) {
        this.id = UUID.randomUUID();
        this. title = title;
        this.description = description;
        this.completed = false;
        this.createdAt = LocalDateTime.now();
    }

    public void complete() {
        if(!completed) {
            this.completed = true;
            this.completedAt = LocalDateTime.now();
        }
    }
}
