package com.ensa.scrum.dto.task;

import com.ensa.scrum.entity.TaskStatus;

public record ResponseTaskDto(
        Long id,
        String title,
        String description,
        TaskStatus status,
        Long assigneeId,
        String assigneeName,
        Long userStoryId
) {
}
