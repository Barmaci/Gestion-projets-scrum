package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.epic.ResponseEpicDto;
import com.ensa.scrum.entity.Epic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EpicMapper {
    @Mapping(target = "productBacklogId", source = "productBacklog.id")
    ResponseEpicDto toResponseEpicDto(Epic epic);
}
