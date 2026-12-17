package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;
import com.ensa.scrum.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    @Mapping(target = "id", source = "project.id")
    ResponseProjectDto toResponseProjectDto(Project project);

}
