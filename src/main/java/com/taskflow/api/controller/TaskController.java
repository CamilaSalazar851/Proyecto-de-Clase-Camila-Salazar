package com.taskflow.api.controller;

import com.taskflow.api.model.Task;
import com.taskflow.api.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) { this.taskService = taskService; }

    @GetMapping
    public List<Task> getAll(@RequestParam(required = false) Boolean completed,
                             @RequestParam(required = false) String search) {
        return taskService.filterTasks(completed, search);
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        return taskService.createTask(task.getTitle(), task.getDescription());
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> complete(@PathVariable Long id) {
        return ResponseEntity.of(taskService.markAsCompleted(id));
    }
}
