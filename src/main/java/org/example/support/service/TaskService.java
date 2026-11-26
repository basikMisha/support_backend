package org.example.support.service;

import lombok.RequiredArgsConstructor;
import org.example.support.dto.task.CreateTaskDto;
import org.example.support.dto.task.TaskResponseDto;
import org.example.support.entity.Project;
import org.example.support.entity.Task;
import org.example.support.entity.User;
import org.example.support.entity.enums.Role;
import org.example.support.entity.enums.TaskStatus;
import org.example.support.exception.ResourseNotFoundException;
import org.example.support.mapper.TaskMapper;
import org.example.support.repository.ProjectRepository;
import org.example.support.repository.TaskRepository;
import org.example.support.repository.UserRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.AccessDeniedException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private  final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final TaskMapper taskMapper;

    @Transactional
    public TaskResponseDto createTask(CreateTaskDto dto, Long adminId) {
        User admin = userRepository.findById(adminId).orElseThrow(() -> new ResourseNotFoundException(
                "User not found id: " + "id"
        ));
        if (admin.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Tasks can create only administrators");
        }

        Project project = projectRepository.findById(dto.projectId())
                .orElseThrow(() -> new ResourseNotFoundException(
                        "Project not found id: " + dto.projectId()
                ));
        Task task = taskMapper.toEntity(dto, project, admin);
        Task savedTask = taskRepository.save(task);
        return taskMapper.toDto(savedTask);
    }

    @Transactional
    public TaskResponseDto assignSpecialist(
            Long taskId,
            Long specialistId,
            Long adminId
    ) {
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new ResourseNotFoundException(
                        "User not found id: " + adminId
                ));

        if (admin.getRole() != Role.ADMIN) {
            throw new AccessDeniedException(
                    "Only administrators can assign specialists"
            );
        }

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourseNotFoundException(
                        "Task not found id: " + taskId
                ));

        User specialist = userRepository.findById(specialistId)
                .orElseThrow(() -> new ResourseNotFoundException(
                        "User not found id: " + specialistId
                ));

        if (specialist.getRole() != Role.SPECIALIST) {
            throw new IllegalArgumentException(
                    "Only specialists can be assigned to tasks"
            );
        }

        task.setUser(specialist);

        return taskMapper.toDto(task);
    }

    @Transactional
    public TaskResponseDto updateTaskStatus(Long taskId, TaskStatus newStatus, Long currentUserId) {
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new ResourseNotFoundException("User not found id: " + currentUserId));
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourseNotFoundException("Task not found id: " + taskId));
        if(currentUser.getRole() == Role.SPECIALIST) {
            if(task.getUser() == null || !task.getUser().getId().equals(currentUserId)) {
                throw new AccessDeniedException("You can only update tasks assigned to you");
            }
        } else if (currentUser.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("You dont have permissions to update");
        }

        task.setStatus(newStatus);
        return taskMapper.toDto(task);
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDto> findAllForUser(
            Long currentUserId,
            Long projectId,
            TaskStatus status,
            Sort.Direction direction
    ) {
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new ResourseNotFoundException("User not found"));

        boolean isAdmin;

        if(currentUser.getRole() == Role.ADMIN) {
            isAdmin = true;
        } else if (currentUser.getRole() == Role.SPECIALIST) {
            isAdmin = false;
        } else {
            throw new AccessDeniedException("Access denied");
        }
        Sort sort = Sort.by(direction, "createdAt");

        List<Task> tasks = taskRepository.findTasksForUser(
                currentUserId,
                isAdmin,
                projectId,
                status,
                sort
        );
        return tasks.stream().map(taskMapper::toDto).toList();
    }

}
