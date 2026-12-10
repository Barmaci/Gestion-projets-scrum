package com.ensa.scrum.dto.task;

public record ResponseTaskDto(Long id, String titre, String description, Long userStoryId) {
}
