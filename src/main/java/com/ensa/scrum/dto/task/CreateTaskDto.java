package com.ensa.scrum.dto.task;

import com.ensa.scrum.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;

public record CreateTaskDto(
        @NotBlank String title,
        @NotBlank String description,
        Long assigneeId,
        TaskStatus status
) {
}
