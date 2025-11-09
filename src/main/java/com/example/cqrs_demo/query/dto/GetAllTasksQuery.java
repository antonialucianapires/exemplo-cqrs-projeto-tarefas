package com.example.cqrs_demo.query.dto;

public record GetAllTasksQuery(Boolean isCompleted) {

    public static GetAllTasksQuery all() {
        return new GetAllTasksQuery(null);
    }

    public static GetAllTasksQuery pending() {
        return new GetAllTasksQuery(false);
    }

    public static GetAllTasksQuery completed() {
        return new GetAllTasksQuery(true);
    }
}