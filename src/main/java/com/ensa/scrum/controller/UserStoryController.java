package com.ensa.scrum.controller;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.service.contract.IUserStoryService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
// REST controller for User Story CRUD and progress transitions.

@RestController
@RequestMapping("/product-backlogs/{productBacklogId}")
@RequiredArgsConstructor
public class UserStoryController {

    private final IUserStoryService userStoryService;

    @GetMapping("/epics/{epicId}/user-stories")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<List<ResponseUserStoryDto>> readAll(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId) {
        return ResponseEntity.ok(userStoryService.findAllByEpic(productBacklogId, epicId));
    }

    @PostMapping("/epics/{epicId}/user-stories")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseUserStoryDto> create(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId,
            @Valid @RequestBody CreateUserStoryDto dto) {

        ResponseUserStoryDto created = userStoryService.create(productBacklogId, epicId, dto);

        return ResponseEntity.created(
                URI.create("/product-backlogs/" + productBacklogId
                        + "/epics/" + epicId
                        + "/user-stories/" + created.id())
        ).body(created);
    }
    @GetMapping("/epics/{epicId}/user-stories/{userStoryId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseUserStoryDto> get(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId,
            @PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.get(productBacklogId, epicId, userStoryId));
    }

    @PutMapping("/epics/{epicId}/user-stories/{userStoryId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseUserStoryDto> update(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId,
            @PathVariable Long userStoryId,
            @Valid @RequestBody CreateUserStoryDto dto) {
        return ResponseEntity.ok(userStoryService.update(productBacklogId, epicId, userStoryId, dto));
    }

    @DeleteMapping("/epics/{epicId}/user-stories/{userStoryId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<Void> delete(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId,
            @PathVariable Long userStoryId) {
        userStoryService.delete(productBacklogId, epicId, userStoryId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/epics/{epicId}/user-stories/{userStoryId}/move/{targetEpicId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseUserStoryDto> moveToEpic(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId,
            @PathVariable Long userStoryId,
            @PathVariable Long targetEpicId) {
        return ResponseEntity.ok(userStoryService.moveToEpic(productBacklogId, userStoryId, targetEpicId));
    }

    // Moves a User Story to in-progress status.
    @PatchMapping("/{userStoryId}/in-progress")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseUserStoryDto> startProgress(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.startProgress(userStoryId));
    }

    // Moves a User Story to blocked status.
    @PatchMapping("/{userStoryId}/blocked")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseUserStoryDto> block(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.block(userStoryId));
    }

    // Moves a User Story to in-test status.
    @PatchMapping("/{userStoryId}/in-test")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).DEVELOPER)")
    public ResponseEntity<ResponseUserStoryDto> sendToTest(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.sendToTest(userStoryId));
    }

    // Moves a User Story to tested status.
    @PatchMapping("/{userStoryId}/tested")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).TESTER)")
    public ResponseEntity<ResponseUserStoryDto> markTested(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.markTested(userStoryId));
    }

    // Moves a User Story to done status.
    @PatchMapping("/{userStoryId}/done")
    @PreAuthorize("@projectAuthorizationService.hasRoleForUserStory(authentication.principal.id, #userStoryId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseUserStoryDto> complete(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.complete(userStoryId));
    }

}
