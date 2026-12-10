package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.project.ProjectDto;

import java.util.List;

public interface IProjectService {

    public List<ProjectDto> findAll();

    public ProjectDto createProject(ProjectDto projectDto);
}
