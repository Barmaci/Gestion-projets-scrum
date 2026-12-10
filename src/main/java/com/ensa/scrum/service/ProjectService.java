package com.ensa.scrum.service;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProjectMapper;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.contract.IProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectService implements IProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper mapper;


    @Override
    @Transactional
    public ProjectDto createProject(ProjectDto projectDto) {
        Project project =
                Project.builder()
                .name(projectDto.name())
                .build();

        project = projectRepository.save(project);

        return mapper.toCreateProjectDto(project);
    }
}
