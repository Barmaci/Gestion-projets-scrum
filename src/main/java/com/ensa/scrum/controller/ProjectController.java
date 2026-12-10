package com.ensa.scrum.controller;

import com.ensa.scrum.dto.project.ProjectDto;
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

    @GetMapping
    public ResponseEntity<List<ProjectDto>> findAll(){
        return ResponseEntity.ok( projectService.findAll());
    }

    @PostMapping
    public ResponseEntity<ProjectDto> create(@Valid @RequestBody ProjectDto projectDto, HttpServletRequest request){
       ProjectDto dto = projectService.createProject(projectDto);

       return ResponseEntity.created(
               URI.create(request.getRequestURL().toString() + "/id")
       ).body(dto);
    }

}
