package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.productbacklog.ResponseProductBacklogDto;
import com.ensa.scrum.entity.ProductBacklog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductBacklogMapper {
    @Mapping(target = "projectName", source = "project.name")
    ResponseProductBacklogDto toResponseProductBacklogDto(ProductBacklog backlog);
}
