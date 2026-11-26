package org.example.support.service;

import lombok.RequiredArgsConstructor;
import org.example.support.dto.dashboard.DashboardStatsDto;
import org.example.support.entity.enums.TaskStatus;
import org.example.support.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TaskRepository taskRepository;

    public DashboardStatsDto getStats() {

        Map<TaskStatus, Long> tasksByStatus = new EnumMap<>(TaskStatus.class);

        for (TaskStatus status : TaskStatus.values()) {
            tasksByStatus.put(status, 0L);
        }

        taskRepository.countTasksByStatus().forEach(result ->
                tasksByStatus.put(result.getStatus(), result.getCount())
        );

        Long totalTasks = tasksByStatus.values()
                .stream()
                .mapToLong(Long::longValue)
                .sum();

        return new DashboardStatsDto(totalTasks, tasksByStatus);
    }
}