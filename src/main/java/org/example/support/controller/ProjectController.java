package org.example.support.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.support.dto.project.CreateProjectDto;
import org.example.support.dto.project.ProjectResponseDto;
import org.example.support.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @PostMapping
    public ProjectResponseDto createProject(
            @Valid @RequestBody CreateProjectDto dto
    ) {
        return projectService.createProject(dto);
    }

    @GetMapping
    public List<ProjectResponseDto> findAll() {
        return projectService.findAll();
    }

    @GetMapping("/{id}")
    public ProjectResponseDto findById(@PathVariable Long id) {
        return projectService.findById(id);
    }
}
