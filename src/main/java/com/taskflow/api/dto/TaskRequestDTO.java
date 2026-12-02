package com.taskflow.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para crear o actualizar una tarea")
public record TaskRequestDTO(@NotBlank(message = "El titulo no puede estar vacio")
        @Size(min = 3, max = 100, message = "El titulo debe tener entre 3 y 100 caracteres")
        @Schema(example = "Integrar Swagger") String title, @Size(max = 500, message = "Maximo 500 caracteres")
        @Schema(example = "Agregar springdoc en pom.xml") String description) {}
