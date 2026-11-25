package com.taskflow.api.dto;

import java.time.LocalDateTime;

public record TaskStatsResponse(int totalTasks, int completedTasks, int pendingTasks,
                                String environment, LocalDateTime generatedAt) {}
