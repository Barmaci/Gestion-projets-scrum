package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.entity.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectDto toCreateProjectDto(Project project);
}
