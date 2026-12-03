package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @NotBlank @Schema(example = "admin") String username,
        @NotBlank @Schema(example = "admin123") String password) {}
