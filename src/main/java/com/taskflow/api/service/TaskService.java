package com.taskflow.api.service;

import com.taskflow.api.model.Task;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class TaskService {
    private final List<Task> tasks = new CopyOnWriteArrayList<>(List.of(
            new Task(1L, "Configurar proyecto", "Spring Initializr"),
            new Task(2L, "Crear servicio", "Inyeccion por constructor")));

    public List<Task> getAllTasks() { return tasks; }

    public Optional<Task> markAsCompleted(Long id) {
        Optional<Task> found = tasks.stream().filter(t -> t.getId().equals(id)).findFirst();
        found.ifPresent(t -> t.setCompleted(true));
        return found;
    }
}
