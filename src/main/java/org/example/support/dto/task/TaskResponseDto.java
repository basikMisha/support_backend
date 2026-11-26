package org.example.support.dto.task;

import org.example.support.entity.enums.TaskPriority;
import org.example.support.entity.enums.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponseDto(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        Long projectId,
        String projectName,
        Long userId,
        String userUsername,
        Long createdById,
        String createdByUsername,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
