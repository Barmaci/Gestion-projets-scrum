package com.ensa.scrum.dto.projectmember;

import com.ensa.scrum.entity.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record RequestProjectMemberDto(
        @NotNull Long userId,
        @NotNull ProjectRole role
) {
}
