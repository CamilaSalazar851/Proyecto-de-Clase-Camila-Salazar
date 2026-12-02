package com.taskflow.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para crear una categoria")
public record CategoryRequestDTO(@NotBlank(message = "El nombre es obligatorio") @Size(max = 50) @Schema(example = "Trabajo") String name, @Size(max = 255) @Schema(example = "Proyectos laborales") String description) {}
