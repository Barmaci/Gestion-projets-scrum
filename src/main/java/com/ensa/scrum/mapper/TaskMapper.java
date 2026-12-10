package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.task.ResponseTaskDto;
import com.ensa.scrum.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    @Mapping(target = "userStoryId", source = "userStory.id")
    ResponseTaskDto toResponseTaskDto(Task task);
}
