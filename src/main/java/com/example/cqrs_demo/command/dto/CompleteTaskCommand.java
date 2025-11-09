package com.example.cqrs_demo.command.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CompleteTaskCommand(
        @NotNull(message = "O ID da task é obrigatório")
        UUID taskId
) {
}
