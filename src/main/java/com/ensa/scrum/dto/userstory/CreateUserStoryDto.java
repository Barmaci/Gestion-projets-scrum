package com.ensa.scrum.dto.userstory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.util.Optional;

public record CreateUserStoryDto(
        @NotBlank String title,
        @NotBlank String description,
        @Positive Integer priority,
        Optional<Long> epicId
) {
}
