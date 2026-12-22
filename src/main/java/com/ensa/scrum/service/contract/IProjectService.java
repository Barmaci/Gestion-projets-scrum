package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;

import java.util.List;

// Service contract for project operations.
public interface IProjectService {

    // Returns all matching resources.
    public List<ResponseProjectDto> findAll();

    ResponseProjectDto createProject(ProjectDto projectDto, Long ownerUserId);

    // Returns one resource for the given identifiers.
    public ResponseProjectDto get(Long projectId);

    void delete(Long projectId);

    ResponseProjectDto update(Long projectId, ProjectDto projectDto);
}
