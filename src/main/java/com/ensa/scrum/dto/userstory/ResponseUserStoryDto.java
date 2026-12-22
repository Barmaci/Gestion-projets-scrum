package com.ensa.scrum.dto.userstory;

import com.ensa.scrum.entity.UserStoryStatus;

public record ResponseUserStoryDto(
        Long id,
        String title,
        String description,
        Integer priority,
        String acceptanceCriteria,
        UserStoryStatus status,
        Long epicId,
        Long productBacklogId,
        Long sprintBacklogId
) {
}
