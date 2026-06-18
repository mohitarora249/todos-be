package com.mohit.task.repository;

import com.mohit.task.entity.Task;
import com.mohit.task.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    Page<Task> findByStatus(TaskStatus status, Pageable pageable);

    List<Task> findByDueDate(LocalDate dueDate);

    List<Task> findByDueDateBefore(LocalDate date);

    long countByStatus(TaskStatus status);
}
