package com.taskflow.api.service;

import com.taskflow.api.model.Task;
import com.taskflow.api.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) { this.taskRepository = taskRepository; }

    @Transactional(readOnly = true)
    public List<Task> getAllTasks() { return taskRepository.findAll(); }

    @Transactional(readOnly = true)
    public List<Task> filterTasks(Boolean completed, String search) {
        if (completed != null) return taskRepository.findByCompleted(completed);
        if (search != null && !search.isBlank()) return taskRepository.findByTitleContainingIgnoreCase(search);
        return taskRepository.findAll();
    }

    public Task createTask(String title, String description) {
        return taskRepository.save(new Task(title, description));
    }

    public Optional<Task> markAsCompleted(Long id) {
        return taskRepository.findById(id).map(task -> {
            task.setCompleted(true);
            return taskRepository.save(task);
        });
    }
}
