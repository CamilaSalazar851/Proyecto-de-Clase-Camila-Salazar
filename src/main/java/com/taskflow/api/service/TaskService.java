package com.taskflow.api.service;

import com.taskflow.api.model.Task;
import com.taskflow.api.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) { this.taskRepository = taskRepository; }

    public List<Task> getAllTasks() { return taskRepository.findAll(); }

    public Optional<Task> markAsCompleted(Long id) {
        return taskRepository.findById(id).map(task -> {
            task.setCompleted(true);
            return taskRepository.save(task);
        });
    }
}
