package com.ensa.scrum;

import com.ensa.scrum.dto.backlog.CreateProductBacklogDto;
import com.ensa.scrum.dto.backlog.ResponseProductBacklogDto;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProductBacklogMapper;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.ProductBacklogService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductBacklogServiceTests {

    @Mock
    ProductBacklogRepository productBacklogRepository;
    @Mock
    ProjectRepository projectRepository;

    @Mock
    ProductBacklogMapper mapper;

    @InjectMocks
    ProductBacklogService service;

    @Test
    void createBacklogWithExistingProjectAndDto() {
        // Arrange
        Long projectId = 1L;
        CreateProductBacklogDto dto = new CreateProductBacklogDto("Backlog Principal");

        Project project = Project.builder()
                .name("Mon Projet")
                .build();
        project.setId(projectId);

        ResponseProductBacklogDto expected = new ResponseProductBacklogDto(1L, "Backlog Principal", "Mon Projet");

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));
        when(productBacklogRepository.save(any(ProductBacklog.class))
        ).thenAnswer(inv -> inv.getArgument(0));

        when(mapper.toResponseProductBacklogDto(any(ProductBacklog.class))).thenReturn(expected);

        // Act
        ResponseProductBacklogDto result = service.create(projectId, dto);

        // Assert
        assertNotNull(result);
        assertEquals("Backlog Principal", result.name());
        assertEquals("Mon Projet", result.projectName());
    }
}
