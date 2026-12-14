package com.ensa.scrum.service;

import com.ensa.scrum.dto.backlog.CreateProductBacklogDto;
import com.ensa.scrum.dto.backlog.ResponseProductBacklogDto;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProductBacklogMapper;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.contract.IProductBacklogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductBacklogService implements IProductBacklogService {

    private final ProductBacklogRepository productBacklogRepository;
    private final ProjectRepository projectRepository;
    private final ProductBacklogMapper mapper;


    // Methode pour creer un product backlog
    @Override
    @Transactional
    public ResponseProductBacklogDto create(Long projectId, CreateProductBacklogDto dto) {
        Project project = projectRepository
                .findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not Found!"));

        ProductBacklog backlog = ProductBacklog.builder()
                .name(dto.name())
                .project(project)
                .build();

        return mapper.toResponseProductBacklogDto(productBacklogRepository.save(backlog));
    }

    // Method pour aller chercher un product backlog
    @Override
    @Transactional(readOnly = true)
    public ResponseProductBacklogDto get(Long productBacklogId) {
        ProductBacklog backlog = productBacklogRepository
                .findById(productBacklogId)
                .orElseThrow(() -> new RuntimeException("Product backlog not Found!"));

        return mapper.toResponseProductBacklogDto(backlog);
    }

    @Override
    public List<ResponseProductBacklogDto> getAllForProject(Long projectId) {
        List<ProductBacklog> productBacklogs = productBacklogRepository.findByProjectId(projectId);

        return productBacklogs.stream().map(mapper::toResponseProductBacklogDto).toList();
    }
}
