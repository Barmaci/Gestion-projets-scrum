package com.ensa.scrum.dto.project;

import jakarta.validation.constraints.NotBlank;

public record ProjectDto(@NotBlank String name) {
}
