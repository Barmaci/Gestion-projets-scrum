package com.ensa.scrum.dto.epic;

import jakarta.validation.constraints.NotBlank;

public record CreateEpicDto(@NotBlank String title, @NotBlank String description) {
}
