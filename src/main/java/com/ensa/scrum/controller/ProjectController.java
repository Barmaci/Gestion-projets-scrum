package com.ensa.scrum.controller;

import com.ensa.scrum.auth.AuthUserDetails;
import com.ensa.scrum.dto.productbacklog.ResponseProductBacklogDto;
import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;
import com.ensa.scrum.service.contract.IProductBacklogService;
import com.ensa.scrum.service.contract.IProjectService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
// REST controller for project CRUD and project-level Backlog access.

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final IProjectService projectService;
    private final IProductBacklogService productBacklogService;

    // Returns all matching resources.
    @GetMapping
    public ResponseEntity<List<ResponseProjectDto>> findAll() {
        return ResponseEntity.ok(projectService.findAll());
    }

    @PostMapping
    public ResponseEntity<ResponseProjectDto> create(@Valid @RequestBody ProjectDto projectDto,
                                                     @AuthenticationPrincipal AuthUserDetails user,
                                                     HttpServletRequest request) {
        ResponseProjectDto dto = projectService.createProject(projectDto, user.getId());

        return ResponseEntity.created(
                URI.create(request.getRequestURL().toString() + "/" + dto.id())
        ).body(dto);
    }

    // Returns one resource for the given identifiers.
    @GetMapping("/{projectId}")
    @PreAuthorize("@projectAuthorizationService.isMember(authentication.principal.id, #projectId)")
    public ResponseEntity<ResponseProjectDto> get(@PathVariable Long projectId) {
        ResponseProjectDto dto = projectService.get(projectId);

        return ResponseEntity.ok(dto);
    }

    // Returns the requested resource.
    @GetMapping("/{projectId}/product-backlogs")
    @PreAuthorize("@projectAuthorizationService.isMember(authentication.principal.id, #projectId)")
    public ResponseEntity<List<ResponseProductBacklogDto>> getProductBacklogs(@PathVariable Long projectId) {
        return ResponseEntity.ok(productBacklogService.getAllForProject(projectId));
    }

    @PutMapping("/{projectId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseProjectDto> update(
            @PathVariable Long projectId,
            @Valid @RequestBody ProjectDto projectDto) {
        return ResponseEntity.ok(projectService.update(projectId, projectDto));
    }

    // Deletes an existing resource.
    @DeleteMapping("/{projectId}")
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #projectId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<Void> deleteProject(@PathVariable Long projectId){
        projectService.delete(projectId);
        return ResponseEntity.noContent().build();
    }
}
