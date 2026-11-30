package com.taskflow.api.service;

import com.taskflow.api.dto.TaskStatsResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import com.taskflow.api.dto.TaskResponseDTO;

@Service
public class TaskStatsService {
    private final TaskService taskService;
    private final String environment;

    public TaskStatsService(TaskService taskService,
                            @Value("${taskflow.environment:Desconocido}") String environment) {
        this.taskService = taskService;
        this.environment = environment;
    }

    public TaskStatsResponse calculateStats() {
        var tasks = taskService.getAllTasks(null, null);
        int total = tasks.size();
        int completed = (int) tasks.stream().filter(TaskResponseDTO::completed).count();
        return new TaskStatsResponse(total, completed, total - completed, environment, LocalDateTime.now());
    }
}
