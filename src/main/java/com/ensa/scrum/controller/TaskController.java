package com.ensa.scrum.controller;

import com.ensa.scrum.dto.task.CreateTaskDto;
import com.ensa.scrum.dto.task.ResponseTaskDto;
import com.ensa.scrum.entity.TaskStatus;
import com.ensa.scrum.service.contract.ITaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
// REST controller for Task CRUD and status updates.

@RestController
@RequestMapping("/user-stories/{userStoryId}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final ITaskService taskService;

    @PostMapping
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).SCRUM_MASTER)")
    public ResponseEntity<ResponseTaskDto> create(
            @PathVariable Long userStoryId,
            @Valid @RequestBody CreateTaskDto dto) {
        ResponseTaskDto created = taskService.create(userStoryId, dto);

        return ResponseEntity.created(
                URI.create("/user-stories/" + userStoryId + "/tasks/" + created.id())
        ).body(created);
    }

    // Returns all matching resources.
    @GetMapping
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<List<ResponseTaskDto>> findAll(@PathVariable Long userStoryId){
        return ResponseEntity.ok(taskService.getAll(userStoryId));
    }

    @GetMapping("/{taskId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseTaskDto> get(
            @PathVariable Long userStoryId,
            @PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.get(userStoryId, taskId));
    }

    @PutMapping("/{taskId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseTaskDto> update(
            @PathVariable Long userStoryId,
            @PathVariable Long taskId,
            @Valid @RequestBody CreateTaskDto dto) {
        return ResponseEntity.ok(taskService.update(userStoryId, taskId, dto));
    }

    @PatchMapping("/{taskId}/status")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseTaskDto> changeStatus(
            @PathVariable Long userStoryId,
            @PathVariable Long taskId,
            @RequestParam TaskStatus status) {
        return ResponseEntity.ok(taskService.changeStatus(userStoryId, taskId, status));
    }

    @PatchMapping("/{taskId}/assignee/{assigneeId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseTaskDto> assignUser(
            @PathVariable Long userStoryId,
            @PathVariable Long taskId,
            @PathVariable Long assigneeId) {
        return ResponseEntity.ok(taskService.assignUser(userStoryId, taskId, assigneeId));
    }

    @DeleteMapping("/{taskId}/assignee")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseTaskDto> unassignUser(
            @PathVariable Long userStoryId,
            @PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.unassignUser(userStoryId, taskId));
    }

    @DeleteMapping("/{taskId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).SCRUM_MASTER)")
    public ResponseEntity<Void> delete(
            @PathVariable Long userStoryId,
            @PathVariable Long taskId) {
        taskService.delete(userStoryId, taskId);
        return ResponseEntity.noContent().build();
    }
}
