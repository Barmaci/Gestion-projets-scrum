package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.projectmember.ResponseProjectMemberDto;
import com.ensa.scrum.entity.ProjectMember;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userName", source = "user.name")
    @Mapping(target = "userEmail", source = "user.email")
    @Mapping(target = "projectId", source = "project.id")
    ResponseProjectMemberDto toResponseProjectMemberDto(ProjectMember projectMember);
}
