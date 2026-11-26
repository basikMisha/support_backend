package org.example.support.mapper;
import org.example.support.dto.project.ProjectResponseDto;
import org.example.support.entity.Project;
import org.example.support.dto.project.CreateProjectDto;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {
    public Project toEntity(CreateProjectDto dto) {
        return new Project( dto.name(), dto.description());
    }

    public ProjectResponseDto toDto(Project project) {
        return new ProjectResponseDto(
                project.getId(),
                project.getName(),
                project.getDescription()
        );
    }
}
