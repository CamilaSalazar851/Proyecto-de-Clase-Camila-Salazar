package com.taskflow.api.service;

import com.taskflow.api.dto.TaskRequestDTO;
import com.taskflow.api.dto.TaskResponseDTO;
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
    public List<TaskResponseDTO> getAllTasks(Boolean completed, String search) {
        List<Task> tasks;
        if (completed != null) tasks = taskRepository.findByCompleted(completed);
        else if (search != null && !search.isBlank()) tasks = taskRepository.findByTitleContainingIgnoreCase(search);
        else tasks = taskRepository.findAll();
        return tasks.stream().map(TaskResponseDTO::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public Optional<TaskResponseDTO> getTaskById(Long id) {
        return taskRepository.findById(id).map(TaskResponseDTO::fromEntity);
    }

    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        return TaskResponseDTO.fromEntity(taskRepository.save(new Task(dto.title(), dto.description())));
    }

    public Optional<TaskResponseDTO> updateTask(Long id, TaskRequestDTO dto) {
        return taskRepository.findById(id).map(task -> {
            task.setTitle(dto.title());
            task.setDescription(dto.description());
            return TaskResponseDTO.fromEntity(taskRepository.save(task));
        });
    }

    public Optional<TaskResponseDTO> markAsCompleted(Long id) {
        return taskRepository.findById(id).map(task -> {
            task.setCompleted(true);
            return TaskResponseDTO.fromEntity(taskRepository.save(task));
        });
    }

    public boolean deleteTask(Long id) {
        if (!taskRepository.existsById(id)) return false;
        taskRepository.deleteById(id);
        return true;
    }
}
