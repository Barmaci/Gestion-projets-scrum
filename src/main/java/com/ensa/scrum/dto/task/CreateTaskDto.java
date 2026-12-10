package com.ensa.scrum.dto.task;

import jakarta.validation.constraints.NotBlank;

public record CreateTaskDto(
        @NotBlank String title,
        @NotBlank String description
) {
}
