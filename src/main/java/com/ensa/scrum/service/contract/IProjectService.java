package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;

import java.util.List;

public interface IProjectService {

    public List<ResponseProjectDto> findAll();

    public ResponseProjectDto createProject(ProjectDto projectDto);

    public ResponseProjectDto get(Long projectId);
}
