package com.ensa.scrum.dto.backlog;

import jakarta.validation.constraints.NotBlank;

public record CreateProductBacklogDto(@NotBlank String name) {
}
