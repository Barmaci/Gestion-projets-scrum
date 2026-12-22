package com.ensa.scrum.controller;

import com.ensa.scrum.dto.epic.CreateEpicDto;
import com.ensa.scrum.dto.epic.ResponseEpicDto;
import com.ensa.scrum.service.contract.IEpicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;

import java.net.URI;
import java.util.List;
// REST controller for managing Epics inside a Product Backlog.

@RestController
@RequestMapping("/product-backlogs/{productBacklogId}/epics")
@RequiredArgsConstructor
public class EpicController {

    private final IEpicService epicService;

    @PostMapping
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseEpicDto> create(
            @PathVariable Long productBacklogId,
            @Valid @RequestBody CreateEpicDto dto) {
        ResponseEpicDto created = epicService.createEpic(productBacklogId, dto);

        return ResponseEntity.created(
                URI.create("/product-backlogs/" + productBacklogId + "/epics/" + created.id())
        ).body(created);
    }

    // Returns all matching resources.
    @GetMapping
    @PreAuthorize("@projectAuthorizationService.isMemberForBacklog(authentication.principal.id, #productBacklogId)")
    public ResponseEntity<List<ResponseEpicDto>> getAll(@PathVariable Long productBacklogId) {
        return ResponseEntity.ok(epicService.getAll(productBacklogId));
    }

    @GetMapping("/{epicId}")
    @PreAuthorize("@projectAuthorizationService.isMemberForBacklog(authentication.principal.id, #productBacklogId)")
    public ResponseEntity<ResponseEpicDto> get(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId) {
        return ResponseEntity.ok(epicService.get(productBacklogId, epicId));
    }

    @PutMapping("/{epicId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseEpicDto> update(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId,
            @Valid @RequestBody CreateEpicDto dto) {
        return ResponseEntity.ok(epicService.update(productBacklogId, epicId, dto));
    }

    @DeleteMapping("/{epicId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<Void> delete(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId) {
        epicService.delete(productBacklogId, epicId);
        return ResponseEntity.noContent().build();
    }
}
