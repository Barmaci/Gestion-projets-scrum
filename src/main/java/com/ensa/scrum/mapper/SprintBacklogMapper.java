package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.sprint.ResponseSprintDto;
import com.ensa.scrum.entity.SprintBacklog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SprintBacklogMapper {
    @Mapping(target = "projectId", source = "project.id")
    ResponseSprintDto toResponseSprintDto(SprintBacklog sprint);
}
