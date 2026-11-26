package org.example.support.service;

import lombok.RequiredArgsConstructor;
import org.example.support.dto.project.CreateProjectDto;
import org.example.support.dto.project.ProjectResponseDto;
import org.example.support.entity.Project;
import org.example.support.exception.ResourseNotFoundException;
import org.example.support.mapper.ProjectMapper;
import org.example.support.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    public ProjectResponseDto createProject(CreateProjectDto dto) {
        Project project = projectMapper.toEntity(dto);
        Project savedProject = projectRepository.save(project);
        return projectMapper.toDto(savedProject);
    }

    public ProjectResponseDto findById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourseNotFoundException(
                        "Project not found with id: " + id
                ));

        return projectMapper.toDto(project);
    }

    public List<ProjectResponseDto> findAll() {
        return projectRepository.findAll().stream().map(projectMapper::toDto).toList();
    }
}
