package com.ensa.scrum.dto.userstory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateUserStoryDto(
        @NotBlank String title,
        @NotBlank String description,
        @Positive Integer priority,
        String acceptanceCriteria
) {
}
