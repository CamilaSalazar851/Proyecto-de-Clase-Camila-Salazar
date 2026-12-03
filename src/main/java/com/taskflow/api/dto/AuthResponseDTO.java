package com.taskflow.api.dto;

public record AuthResponseDTO(String token, String tokenType, String role) {}
