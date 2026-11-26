package org.example.support.dto.task;

import jakarta.validation.constraints.NotNull;

public record AssignSpecialistDto(@NotNull Long specialistId) {
}
