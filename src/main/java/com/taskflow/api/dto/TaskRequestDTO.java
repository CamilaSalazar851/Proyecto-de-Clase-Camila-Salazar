package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para crear o actualizar una tarea")
public record TaskRequestDTO(@Schema(example = "Integrar Swagger") String title, @Schema(example = "Agregar springdoc en pom.xml") String description) {}
