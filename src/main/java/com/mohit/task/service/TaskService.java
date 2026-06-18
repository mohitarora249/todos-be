package com.mohit.task.service;

import com.mohit.task.dto.CreateTaskRequest;
import com.mohit.task.dto.TaskResponse;
import com.mohit.task.dto.UpdateTaskRequest;
import com.mohit.task.entity.Task;
import com.mohit.task.enums.TaskStatus;
import com.mohit.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskResponse create(CreateTaskRequest taskRequest) {
        Task task = Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .dueDate(taskRequest.getDueDate())
                .build();
        taskRepository.save(task);
        return TaskResponse.from(task);
    }

    public TaskResponse getById(UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        return TaskResponse.from(task);
    }

    public TaskResponse updateStatus(UUID id, TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setStatus(status);
        taskRepository.save(task);
        return TaskResponse.from(task);
    }

    public TaskResponse update(UUID id, UpdateTaskRequest request) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getDueDate() != null) {
            task.setDueDate(request.getDueDate());
        }
        taskRepository.save(task);
        return TaskResponse.from(task);
    }


    public Page<TaskResponse> getAll(TaskStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        if (status != null) {
            return taskRepository
                    .findByStatus(status, pageable)
                    .map(TaskResponse::from);
        }
        return taskRepository
                .findAll(pageable)
                .map(TaskResponse::from);
    }

    public void delete(UUID id) {
        taskRepository.deleteById(id);
    }
}
