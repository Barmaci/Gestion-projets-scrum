package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.entity.UserStory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserStoryMapper {
    @Mapping(target = "epicId", source = "epic.id")
    @Mapping(target = "productBacklogId", source = "epic.productBacklog.id")
    @Mapping(target = "sprintBacklogId", source = "sprintBacklog.id")
    ResponseUserStoryDto toResponseUserStoryDto(UserStory userStory);
}
