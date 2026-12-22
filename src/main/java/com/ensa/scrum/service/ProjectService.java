package com.ensa.scrum.service;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.entity.ProjectRole;
import com.ensa.scrum.mapper.ProjectMapper;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.contract.IProjectMemberService;
import com.ensa.scrum.service.contract.IProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;
// Business service for project CRUD and project owner bootstrap.

@Service
@RequiredArgsConstructor
public class ProjectService implements IProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper mapper;
    private final IProjectMemberService projectMemberService;

    // Returns all matching resources.
    public List<ResponseProjectDto> findAll() {
        List<Project> projects = projectRepository.findAll();

        return projects.stream()
                .map(mapper::toResponseProjectDto)
                .toList();
    }

    // Creates a new resource.
    @Override
    @Transactional
    public ResponseProjectDto createProject(ProjectDto projectDto, Long ownerUserId) {
        Project project = Project.builder()
                .name(projectDto.name())
                .build();

        project = projectRepository.save(project);
        projectMemberService.assignRole(project.getId(), ownerUserId, ProjectRole.PRODUCT_OWNER);

        return mapper.toResponseProjectDto(project);
    }

    // Returns one resource for the given identifiers.
    public ResponseProjectDto get( Long projectId ){
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project Not Found!"));

        return mapper.toResponseProjectDto(project);
    }

    // Updates an existing resource.
    @Override
    @Transactional
    public ResponseProjectDto update(Long projectId, ProjectDto projectDto) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project Not Found!"));
        project.setName(projectDto.name());
        return mapper.toResponseProjectDto(projectRepository.save(project));
    }

    // Deletes an existing resource.
    @Override
    @Transactional
    public void delete(Long projectId) {
        projectRepository.deleteById(projectId);
    }
}
