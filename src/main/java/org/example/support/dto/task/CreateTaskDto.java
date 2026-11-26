package org.example.support.dto.task;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.support.entity.enums.TaskPriority;

public record CreateTaskDto(
        @NotBlank
        @Size(max = 255)
        String title,

        @NotBlank
        @Size(max = 1000)
        String description,

        @NotNull
        Long projectId,

        @NotNull
        TaskPriority priority
) {

}
