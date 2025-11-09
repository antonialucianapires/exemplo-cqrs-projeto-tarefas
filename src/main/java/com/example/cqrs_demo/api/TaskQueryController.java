package com.example.cqrs_demo.api;

import com.example.cqrs_demo.query.dto.GetAllTasksQuery;
import com.example.cqrs_demo.query.dto.GetTaskByIdQuery;
import com.example.cqrs_demo.query.dto.TaskReadModel;
import com.example.cqrs_demo.query.handler.GetAllTasksQueryHandler;
import com.example.cqrs_demo.query.handler.GetTaskByIdQueryHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskQueryController {

    private final GetTaskByIdQueryHandler getTaskByIdQueryHandler;
    private final GetAllTasksQueryHandler getAllTasksQueryHandler;

    @GetMapping("/{id}")
    public ResponseEntity<TaskReadModel> getTaskById(@PathVariable UUID id) {
        TaskReadModel task = getTaskByIdQueryHandler.handle(new GetTaskByIdQuery(id));
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(task);
    }

    @GetMapping
    public ResponseEntity<List<TaskReadModel>> getAllTasks(@RequestParam(required = false) Boolean completed) {
        GetAllTasksQuery query = new GetAllTasksQuery(completed);
        List<TaskReadModel> tasks = getAllTasksQueryHandler.handle(query);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(tasks);
    }

}
