package com.ensa.scrum.service;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProjectMapper;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.contract.IProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService implements IProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper mapper;

    public List<ResponseProjectDto> findAll() {
        List<Project> projects = projectRepository.findAll();

        return projects.stream()
                .map(mapper::toResponseProjectDto)
                .toList();
    }

    @Override
    @Transactional
    public ResponseProjectDto createProject(ProjectDto projectDto) {
        Project project = Project.builder()
                .name(projectDto.name())
                .build();

        project = projectRepository.save(project);

        return mapper.toResponseProjectDto(project);
    }

    public ResponseProjectDto get( Long projectId ){
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project Not Found!"));

        return mapper.toResponseProjectDto(project);
    }
}
