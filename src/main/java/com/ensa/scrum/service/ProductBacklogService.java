package com.ensa.scrum.service;

import com.ensa.scrum.dto.productbacklog.RequestProductBacklogDto;
import com.ensa.scrum.dto.productbacklog.ResponseProductBacklogDto;
import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProductBacklogMapper;
import com.ensa.scrum.repository.EpicRepository;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.contract.IProductBacklogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
// Business service for Product Backlog CRUD and default Epic creation.

@Service
@RequiredArgsConstructor
public class ProductBacklogService implements IProductBacklogService {

    private final ProductBacklogRepository productBacklogRepository;
    private final ProjectRepository projectRepository;
    private final EpicRepository epicRepository;
    private final ProductBacklogMapper mapper;

    // Creates a new resource.
    @Override
    @Transactional
    public ResponseProductBacklogDto create(RequestProductBacklogDto dto) {
        Project project = projectRepository
                .findById(dto.projectId())
                .orElseThrow(() -> new IllegalArgumentException("Project not found"));

        ProductBacklog backlog = ProductBacklog.builder()
                .name(dto.name())
                .project(project)
                .build();

        backlog = productBacklogRepository.save(backlog);

        Epic epic = Epic.builder()
                .title("Default epic")
                .defaultEpic(true)
                .productBacklog(backlog)
                .build();

        epicRepository.save(epic);

        return mapper.toResponseProductBacklogDto(backlog);
    }

    // Returns one resource for the given identifiers.
    @Override
    @Transactional(readOnly = true)
    public ResponseProductBacklogDto get(Long productBacklogId) {
        ProductBacklog backlog = productBacklogRepository
                .findById(productBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Product backlog not found"));

        return mapper.toResponseProductBacklogDto(backlog);
    }

    // Returns the requested resource.
    @Override
    @Transactional(readOnly = true)
    public List<ResponseProductBacklogDto> getAllForProject(Long projectId) {
        return productBacklogRepository.findByProjectId(projectId).stream()
                .map(mapper::toResponseProductBacklogDto)
                .toList();
    }

    // Updates an existing resource.
    @Override
    @Transactional
    public ResponseProductBacklogDto update(Long productBacklogId, RequestProductBacklogDto dto) {
        ProductBacklog backlog = productBacklogRepository.findById(productBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Product backlog not found"));

        Project project = projectRepository.findById(dto.projectId())
                .orElseThrow(() -> new IllegalArgumentException("Project not found"));

        backlog.setName(dto.name());
        backlog.setProject(project);
        return mapper.toResponseProductBacklogDto(productBacklogRepository.save(backlog));
    }

    // Deletes an existing resource.
    @Override
    @Transactional
    public void delete(Long productBacklogId) {
        ProductBacklog backlog = productBacklogRepository.findById(productBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Product backlog not found"));

        Optional.of(epicRepository.countByProductBacklogId(productBacklogId))
                .filter(count -> count == 0)
                .orElseThrow(() -> new IllegalStateException(
                        "A Product Backlog with Epics cannot be deleted"));

        productBacklogRepository.delete(backlog);
    }
}
