package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para crear una categoria")
public record CategoryRequestDTO(@Schema(example = "Trabajo") String name, @Schema(example = "Proyectos laborales") String description) {}
