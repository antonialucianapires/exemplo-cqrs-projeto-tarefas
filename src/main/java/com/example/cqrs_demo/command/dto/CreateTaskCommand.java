package com.example.cqrs_demo.command.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskCommand(

        @NotBlank(message = "Título é obrigatório")
        @Size(min = 3, max = 100, message = "Título deve ter entre 3 e 100 caracteres")
        String title,

        @Size(max = 1000, message = "Descrição deve ter até 1000 caracteres")
        String description
) {
}
