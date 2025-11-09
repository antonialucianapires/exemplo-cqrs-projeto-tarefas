package com.example.cqrs_demo.query.handler;

import com.example.cqrs_demo.infrastructure.repository.TaskRepository;
import com.example.cqrs_demo.query.dto.GetTaskByIdQuery;
import com.example.cqrs_demo.query.dto.TaskReadModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class GetTaskByIdQueryHandler {

    private final TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public TaskReadModel handle(GetTaskByIdQuery query) {
        log.info("Processando query de busca por ID: {}", query.id());

        return taskRepository.findById(query.id())
                .map(TaskReadModel::fromEntity)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada: " + query.id()));
    }
}
