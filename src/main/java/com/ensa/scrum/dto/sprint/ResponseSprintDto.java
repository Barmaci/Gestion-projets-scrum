package com.ensa.scrum.dto.sprint;

import com.ensa.scrum.entity.SprintStatus;

import java.time.LocalDate;

public record ResponseSprintDto(
        Long id,
        String name,
        String goal,
        LocalDate startDate,
        LocalDate endDate,
        SprintStatus status,
        Long projectId
) {
}
