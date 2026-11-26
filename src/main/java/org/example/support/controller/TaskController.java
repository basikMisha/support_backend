package org.example.support.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.support.dto.task.AssignSpecialistDto;
import org.example.support.dto.task.CreateTaskDto;
import org.example.support.dto.task.TaskResponseDto;
import org.example.support.dto.task.UpdateTaskStatusDto;
import org.example.support.entity.User;
import org.example.support.entity.enums.TaskStatus;
import org.example.support.security.CurrentUserService;
import org.example.support.service.TaskService;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    private final CurrentUserService currentUserService;
    @GetMapping
    public List<TaskResponseDto> findAll(
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false)TaskStatus status,
            @RequestParam(defaultValue = "DESC")Sort.Direction direction
            ) {
        User currentUser = currentUserService.getCurrentUser();
        return taskService.findAllForUser(currentUser.getId(), projectId, status, direction);
    }

    @PostMapping
    public TaskResponseDto createTask(
            @Valid @RequestBody CreateTaskDto dto) {

        User currentUser = currentUserService.getCurrentUser();
        return taskService.createTask(dto, currentUser.getId());
    }

    @PatchMapping("/{taskId}/assignee")
    public TaskResponseDto assignSpecialist(
            @PathVariable Long taskId,
            @Valid @RequestBody AssignSpecialistDto dto) {
        User currentUser = currentUserService.getCurrentUser();
        return taskService.assignSpecialist(taskId, dto.specialistId(), currentUser.getId());
    }
    @PatchMapping("/{taskId}/status")
    public TaskResponseDto updateTaskStatus(
            @PathVariable Long taskId,
            @Valid @RequestBody UpdateTaskStatusDto dto) {

        User currentUser = currentUserService.getCurrentUser();
        return taskService.updateTaskStatus(taskId, dto.status(), currentUser.getId());
    }
}
