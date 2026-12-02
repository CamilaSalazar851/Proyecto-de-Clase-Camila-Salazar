package com.taskflow.api.service;

import com.taskflow.api.exception.ResourceNotFoundException;
import com.taskflow.api.dto.TaskRequestDTO;
import com.taskflow.api.dto.TaskResponseDTO;
import com.taskflow.api.model.Task;
import com.taskflow.api.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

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
    public TaskResponseDTO getTaskById(Long id) {
        return TaskResponseDTO.fromEntity(find(id));
    }

    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        return TaskResponseDTO.fromEntity(taskRepository.save(new Task(dto.title(), dto.description())));
    }

    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {
        Task task = find(id);
        task.setTitle(dto.title());
        task.setDescription(dto.description());
        return TaskResponseDTO.fromEntity(taskRepository.save(task));
    }

    public TaskResponseDTO markAsCompleted(Long id) {
        Task task = find(id);
        task.setCompleted(true);
        return TaskResponseDTO.fromEntity(taskRepository.save(task));
    }

    public void deleteTask(Long id) {
        taskRepository.delete(find(id));
    }

    private Task find(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe la tarea " + id));
    }
}
