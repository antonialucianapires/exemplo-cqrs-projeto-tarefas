package com.example.cqrs_demo.query.handler;

import com.example.cqrs_demo.domain.Task;
import com.example.cqrs_demo.infrastructure.repository.TaskRepository;
import com.example.cqrs_demo.query.dto.GetAllTasksQuery;
import com.example.cqrs_demo.query.dto.TaskReadModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class GetAllTasksQueryHandler {

    private final TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public List<TaskReadModel> handle(GetAllTasksQuery query) {

        List<Task> tasks = fetchTasks(query);

        return tasks.stream()
                .map(TaskReadModel::fromEntity)
                .collect(Collectors.toList());


    }
    private List<Task> fetchTasks(GetAllTasksQuery query) {
        if (query.isCompleted() == null) {
            return taskRepository.findAll();
        }

        if (query.isCompleted()) {
            return taskRepository.findCompletedTasks();
        }

        return taskRepository.findPendingTasks();
    }
}