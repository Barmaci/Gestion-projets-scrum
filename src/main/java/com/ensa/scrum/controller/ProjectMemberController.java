package com.ensa.scrum.controller;

import com.ensa.scrum.dto.projectmember.RequestProjectMemberDto;
import com.ensa.scrum.dto.projectmember.ResponseProjectMemberDto;
import com.ensa.scrum.service.contract.IProjectMemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
// REST controller for project members and their roles.

@RestController
@RequestMapping("/projects/{projectId}/members")
@RequiredArgsConstructor
public class ProjectMemberController {

    private final IProjectMemberService projectMemberService;

    // Returns the members of a project.
    @GetMapping
    @PreAuthorize("@projectAuthorizationService.isMember(authentication.principal.id, #projectId)")
    public ResponseEntity<List<ResponseProjectMemberDto>> getMembers(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectMemberService.getMembers(projectId));
    }

    @PostMapping
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseProjectMemberDto> assignRole(
            @PathVariable Long projectId,
            @Valid @RequestBody RequestProjectMemberDto request,
            HttpServletRequest httpRequest) {
        ResponseProjectMemberDto created = projectMemberService.assignRole(
                projectId, request.userId(), request.role());

        return ResponseEntity.created(URI.create(
                httpRequest.getRequestURL() + "/" + created.userId()
        )).body(created);
    }

    @PutMapping("/{userId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseProjectMemberDto> updateRole(
            @PathVariable Long projectId,
            @PathVariable Long userId,
            @Valid @RequestBody RequestProjectMemberDto request) {
        return ResponseEntity.ok(projectMemberService.updateRole(projectId, userId, request.role()));
    }

    @DeleteMapping("/{userId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<Void> unassignRole(
            @PathVariable Long projectId,
            @PathVariable Long userId) {
        projectMemberService.unassignRole(projectId, userId);
        return ResponseEntity.noContent().build();
    }
}
