package com.ensa.scrum.dto.userstory;

public record ResponseUserStoryDto(
        Long id,
        String title,
        String description,
        Integer priority,
        String status,
        Long epicId,
        Long productBacklogId,
        Long sprintBacklogId
) {
}
