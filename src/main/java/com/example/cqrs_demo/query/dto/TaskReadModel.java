package com.example.cqrs_demo.query.dto;

import com.example.cqrs_demo.domain.Task;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskReadModel(
        UUID id,
        String title,
        String description,
        boolean completed,
        LocalDateTime createdAt,
        LocalDateTime completedAt,
        String status
) {

    public static TaskReadModel fromEntity(Task task) {
        return new TaskReadModel(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getCreatedAt(),
                task.getCompletedAt(),
                calculateStatus(task)
        );
    }

    private static String calculateStatus(Task task) {
        if (task.isCompleted()) {
            return "CONCLUÍDA";
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime createdAt = task.getCreatedAt();

        if (createdAt.plusDays(7).isBefore(now)) {
            return "ATRASADA";
        }

        return "PENDENTE";
    }
}