package com.example.cqrs_demo.command.handler;

import com.example.cqrs_demo.command.dto.CreateTaskCommand;
import com.example.cqrs_demo.domain.Task;
import com.example.cqrs_demo.infrastructure.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreateTaskCommandHandler {

    private final TaskRepository taskRepository;

    public UUID handle(CreateTaskCommand command) {
        log.info("Processando comando de criação de tarefa: {}", command.title());

        Task task = new Task(command.title(), command.description());

        Task savedTask = taskRepository.save(task);

        log.info("Tarefa criada com sucesso. ID: {}", savedTask.getId());

        return savedTask.getId();

    }
}
