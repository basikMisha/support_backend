package org.example.support.dto.dashboard;

import org.example.support.entity.enums.TaskStatus;

import java.util.Map;

public record DashboardStatsDto(
        Long totalTasks,
        Map<TaskStatus, Long> tasksByStatus
) {
}
