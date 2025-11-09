package com.example.cqrs_demo.api;

import com.example.cqrs_demo.command.dto.CompleteTaskCommand;
import com.example.cqrs_demo.command.dto.CreateTaskCommand;
import com.example.cqrs_demo.command.handler.CompleteTaskCommandHandler;
import com.example.cqrs_demo.command.handler.CreateTaskCommandHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskCommandController {

    private final CreateTaskCommandHandler createTaskCommandHandler;
    private final CompleteTaskCommandHandler completeTaskCommandHandler;

    @PostMapping
    public ResponseEntity<UUID> createTask(@Valid @RequestBody CreateTaskCommand command) {
        UUID taskId = createTaskCommandHandler.handle(command);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(taskId);
    }

    @PutMapping("/id/complete")
    public ResponseEntity<Void> completeTask (@Valid @RequestBody CompleteTaskCommand command) {
        completeTaskCommandHandler.handle(command);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

}
