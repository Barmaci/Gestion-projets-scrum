package com.ensa.scrum.service;

import com.ensa.scrum.dto.CreateProjectDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProjectMapper;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.contract.IProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProjectService implements IProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper mapper;

    public ProjectService(ProjectRepository projectRepository, ProjectMapper mapper) {
        this.projectRepository = projectRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public CreateProjectDto createProject(CreateProjectDto createProjectDto) {
        Project project =
                Project.builder()
                .name(createProjectDto.getName())
                .build();

        project = projectRepository.save(project);

        return mapper.toCreateProjectDto(project);
    }
}
