package com.example.cqrs_demo.command.handler;


import com.example.cqrs_demo.command.dto.CompleteTaskCommand;
import com.example.cqrs_demo.domain.Task;
import com.example.cqrs_demo.infrastructure.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompleteTaskCommandHandler {

    private final TaskRepository taskRepository;

    public UUID handle(CompleteTaskCommand command) {
        log.info("Processando comando de completar tarefa: {}", command.taskId());

        Task task = taskRepository.findById(command.taskId()).
                orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada: " + command.taskId()));

        task.complete();

        taskRepository.save(task);

        log.info("Tarefa {} concluída com sucesso", command.taskId());

        return task.getId();
    }
}
