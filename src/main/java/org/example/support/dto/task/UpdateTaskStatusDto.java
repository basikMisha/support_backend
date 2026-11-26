package org.example.support.dto.task;

import jakarta.validation.constraints.NotNull;
import org.example.support.entity.enums.TaskStatus;

public record UpdateTaskStatusDto(@NotNull TaskStatus status) {
}
