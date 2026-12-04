package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.CreateProjectDto;

public interface IProjectService {

    public CreateProjectDto createProject(CreateProjectDto createProjectDto);
}
