package com.ensa.scrum.controller;

import com.ensa.scrum.dto.sprint.CreateSprintDto;
import com.ensa.scrum.dto.sprint.ResponseSprintDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.service.contract.ISprintBacklogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
// REST controller for Sprints and User Story assignment to Sprints.

@RestController
@RequestMapping("/projects/{projectId}/sprints")
@RequiredArgsConstructor
public class SprintBacklogController {

    private final ISprintBacklogService sprintBacklogService;

    @PostMapping
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).SCRUM_MASTER)")
    public ResponseEntity<ResponseSprintDto> create(
            @PathVariable Long projectId,
            @Valid @RequestBody CreateSprintDto dto) {
        ResponseSprintDto created = sprintBacklogService.create(projectId, dto);
        return ResponseEntity.created(URI.create("/projects/" + projectId + "/sprints/" + created.id()))
                .body(created);
    }

    // Returns all matching resources.
    @GetMapping
    @PreAuthorize("@projectAuthorizationService.isMember(authentication.principal.id, #projectId)")
    public ResponseEntity<List<ResponseSprintDto>> getAll(@PathVariable Long projectId) {
        return ResponseEntity.ok(sprintBacklogService.getAll(projectId));
    }

    @GetMapping("/{sprintId}")
    @PreAuthorize("@projectAuthorizationService.isMember(authentication.principal.id, #projectId)")
    public ResponseEntity<ResponseSprintDto> get(
            @PathVariable Long projectId,
            @PathVariable Long sprintId) {
        return ResponseEntity.ok(sprintBacklogService.get(projectId, sprintId));
    }

    @GetMapping("/{sprintId}/user-stories")
    @PreAuthorize("@projectAuthorizationService.isMember(authentication.principal.id, #projectId)")
    public ResponseEntity<List<ResponseUserStoryDto>> getUserStories(
            @PathVariable Long projectId,
            @PathVariable Long sprintId) {
        return ResponseEntity.ok(sprintBacklogService.getUserStories(projectId, sprintId));
    }

    @PutMapping("/{sprintId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).SCRUM_MASTER)")
    public ResponseEntity<ResponseSprintDto> update(
            @PathVariable Long projectId,
            @PathVariable Long sprintId,
            @Valid @RequestBody CreateSprintDto dto) {
        return ResponseEntity.ok(sprintBacklogService.update(projectId, sprintId, dto));
    }

    // Deletes an existing resource.
    @DeleteMapping("/{sprintId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).SCRUM_MASTER)")
    public ResponseEntity<Void> delete(@PathVariable Long projectId, @PathVariable Long sprintId) {
        sprintBacklogService.delete(projectId, sprintId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{sprintId}/user-stories/{userStoryId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).SCRUM_MASTER)")
    public ResponseEntity<Void> assignUserStory(
            @PathVariable Long projectId,
            @PathVariable Long sprintId,
            @PathVariable Long userStoryId) {
        sprintBacklogService.assignUserStory(sprintId, userStoryId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{sprintId}/user-stories/{userStoryId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).SCRUM_MASTER)")
    public ResponseEntity<Void> removeUserStory(
            @PathVariable Long projectId,
            @PathVariable Long sprintId,
            @PathVariable Long userStoryId) {
        sprintBacklogService.removeUserStory(sprintId, userStoryId);
        return ResponseEntity.noContent().build();
    }
}