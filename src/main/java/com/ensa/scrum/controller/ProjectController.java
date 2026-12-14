package com.ensa.scrum.controller;

import com.ensa.scrum.dto.backlog.CreateProductBacklogDto;
import com.ensa.scrum.dto.backlog.ResponseProductBacklogDto;
import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;
import com.ensa.scrum.service.contract.IProductBacklogService;
import com.ensa.scrum.service.contract.IProjectService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final IProjectService projectService;
    private final IProductBacklogService productBacklogService;

    @GetMapping
    public ResponseEntity<List<ResponseProjectDto>> findAll() {
        return ResponseEntity.ok(projectService.findAll());
    }

    @PostMapping
    public ResponseEntity<ResponseProjectDto> create(@Valid @RequestBody ProjectDto projectDto,
                                                     HttpServletRequest request) {
        ResponseProjectDto dto = projectService.createProject(projectDto);

        return ResponseEntity.created(
                URI.create(request.getRequestURL().toString() + "/" + dto.id())
        ).body(dto);
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ResponseProjectDto> get( @PathVariable Long projectId){
        ResponseProjectDto dto = projectService.get(projectId);

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{projectId}/product-backlogs")
    public ResponseEntity<List<ResponseProductBacklogDto>> getProductBacklogs(@PathVariable Long projectId) {
        return ResponseEntity.ok(productBacklogService.getAllForProject(projectId));
    }

    @PostMapping("/{projectId}/product-backlogs")
    public ResponseEntity<ResponseProductBacklogDto> createProductBacklog(
            @PathVariable Long projectId,
            @Valid @RequestBody CreateProductBacklogDto dto,
            HttpServletRequest request) {
        ResponseProductBacklogDto created = productBacklogService.create(projectId, dto);

        return ResponseEntity.created(
                URI.create(request.getRequestURL().toString() + "/" + created.id())
        ).body(created);
    }
}
