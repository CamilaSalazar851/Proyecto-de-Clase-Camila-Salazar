package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.taskflow.api.model.Task;
import java.time.LocalDateTime;

@Schema(description = "Informacion de una tarea")
public record TaskResponseDTO(@Schema(example = "1") Long id, @Schema(example = "Integrar Swagger") String title, @Schema(example = "Agregar springdoc") String description, @Schema(example = "false") boolean completed, @Schema(example = "2026-12-01T18:00:00") LocalDateTime createdAt) {
    public static TaskResponseDTO fromEntity(Task t) {
        return new TaskResponseDTO(t.getId(), t.getTitle(), t.getDescription(), t.isCompleted(), t.getCreatedAt());
    }
}
