package com.ensa.scrum;

import com.ensa.scrum.dto.productbacklog.RequestProductBacklogDto;
import com.ensa.scrum.dto.productbacklog.ResponseProductBacklogDto;
import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProductBacklogMapper;
import com.ensa.scrum.repository.EpicRepository;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.ProductBacklogService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductBacklogServiceTests {

    @Mock
    ProductBacklogRepository productBacklogRepository;
    @Mock
    ProjectRepository projectRepository;
    @Mock
    EpicRepository epicRepository;
    @Mock
    ProductBacklogMapper mapper;

    @InjectMocks
    ProductBacklogService service;

    @Test
    void createBacklogWithExistingProjectAndDto() {
        Long projectId = 1L;
        RequestProductBacklogDto dto = new RequestProductBacklogDto("Backlog Principal", projectId);

        Project project = Project.builder()
                .name("Mon Projet")
                .build();
        project.setId(projectId);

        ResponseProductBacklogDto expected = new ResponseProductBacklogDto(1L, "Backlog Principal", "Mon Projet");

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));
        when(productBacklogRepository.save(any(ProductBacklog.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        when(epicRepository.save(any(Epic.class))).thenAnswer(inv -> inv.getArgument(0));
        when(mapper.toResponseProductBacklogDto(any(ProductBacklog.class))).thenReturn(expected);

        ResponseProductBacklogDto result = service.create(dto);

        assertNotNull(result);
        assertEquals("Backlog Principal", result.name());
        assertEquals("Mon Projet", result.projectName());
        verify(epicRepository).save(any(Epic.class));
    }
}
