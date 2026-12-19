package com.ensa.scrum.dto.productbacklog;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RequestProductBacklogDto(
        @NotBlank String name,
        @NotNull @Positive Long projectId
) {
}
