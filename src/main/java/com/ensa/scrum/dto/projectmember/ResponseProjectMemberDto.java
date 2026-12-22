package com.ensa.scrum.dto.projectmember;

import com.ensa.scrum.entity.ProjectRole;

public record ResponseProjectMemberDto(
        Long id,
        Long userId,
        String userName,
        String userEmail,
        Long projectId,
        ProjectRole role
) {
}
