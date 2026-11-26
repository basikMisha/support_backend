package org.example.support.mapper;

import org.example.support.dto.task.CreateTaskDto;
import org.example.support.dto.task.TaskResponseDto;
import org.example.support.entity.Project;
import org.example.support.entity.Task;
import org.example.support.entity.User;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public Task toEntity (CreateTaskDto dto, Project project, User createdBy) {
        return new Task (
                dto.title(),
                dto.description(),
                dto.priority(),
                project,
                createdBy
        );
    }
    public TaskResponseDto toDto(Task task) {
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getProject().getId(),
                task.getProject().getName(),
                task.getUser() != null ? task.getUser().getId() : null,
                task.getUser() != null ? task.getUser().getUsername() : null,
                task.getCreatedBy().getId(),
                task.getCreatedBy().getUsername(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }


}
