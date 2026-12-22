package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.projectmember.ResponseProjectMemberDto;
import com.ensa.scrum.entity.ProjectRole;

import java.util.List;

// Service contract for project member operations.
public interface IProjectMemberService {
    ResponseProjectMemberDto assignRole(Long projectId, Long userId, ProjectRole role);

    void unassignRole(Long projectId, Long userId);

    ResponseProjectMemberDto updateRole(Long projectId, Long userId, ProjectRole role);

    List<ResponseProjectMemberDto> getMembers(Long projectId);
}
