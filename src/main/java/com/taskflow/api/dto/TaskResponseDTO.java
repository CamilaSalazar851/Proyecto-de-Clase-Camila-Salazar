package com.taskflow.api.dto;

import com.taskflow.api.model.Task;
import java.time.LocalDateTime;

public record TaskResponseDTO(Long id, String title, String description, boolean completed, LocalDateTime createdAt) {
    public static TaskResponseDTO fromEntity(Task t) {
        return new TaskResponseDTO(t.getId(), t.getTitle(), t.getDescription(), t.isCompleted(), t.getCreatedAt());
    }
}
