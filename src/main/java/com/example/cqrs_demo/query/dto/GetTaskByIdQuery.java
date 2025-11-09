package com.example.cqrs_demo.query.dto;

import java.util.UUID;

public record GetTaskByIdQuery(UUID id) {

    public GetTaskByIdQuery {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
    }
}