package com.example.cqrs_demo.infrastructure.repository;

import com.example.cqrs_demo.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

    /**
     * Query customizada para buscar tarefas não concluídas.
     * Será usado no lado de QUERY.
     */
    @Query("SELECT t FROM Task t WHERE t.completed = false ORDER BY t.createdAt DESC")
    List<Task> findPendingTasks();

    /**
     * Query customizada para buscar tarefas concluídas.
     * Será usado no lado de QUERY.
     */
    @Query("SELECT t FROM Task t WHERE t.completed = true ORDER BY t.completedAt DESC")
    List<Task> findCompletedTasks();
}
