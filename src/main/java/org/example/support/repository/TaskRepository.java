package org.example.support.repository;

import org.example.support.entity.Task;
import org.example.support.entity.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    @Query("""
        SELECT t FROM Task t
        WHERE (:isAdmin = true OR t.user.id = :userId)
          AND (:projectId IS NULL OR t.project.id = :projectId)
          AND (:status IS NULL OR t.status = :status)
    """)
    List<Task> findTasksForUser(
            @Param("userId") Long userId,
            @Param("isAdmin") boolean isAdmin,
            @Param("projectId") Long projectId,
            @Param("status") TaskStatus status,
            Sort sort
    );

    @Query("""
        SELECT t.status AS status, COUNT(t) AS count
        FROM Task t
        GROUP BY t.status
    """)
    List<TaskStatusCount> countTasksByStatus();

    interface TaskStatusCount {
        TaskStatus getStatus();
        Long getCount();
    }
}
