package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.taskflow.api.model.Category;

@Schema(description = "Informacion de una categoria")
public record CategoryResponseDTO(@Schema(example = "1") Long id, @Schema(example = "Trabajo") String name, @Schema(example = "Proyectos laborales") String description) {
    public static CategoryResponseDTO fromEntity(Category c) {
        return new CategoryResponseDTO(c.getId(), c.getName(), c.getDescription());
    }
}
