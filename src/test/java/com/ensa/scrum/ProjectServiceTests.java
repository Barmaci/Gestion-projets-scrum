package com.ensa.scrum;

import com.ensa.scrum.dto.CreateProjectDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.mapper.ProjectMapper;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTests {

    @Mock ProjectRepository projectRepository;
    @Mock ProjectMapper mapper;

    @InjectMocks ProjectService projectService;

    @Test
    void createProject_enregistre_et_retourne_le_dto() {
        CreateProjectDto dto = new CreateProjectDto();
        dto.setName("Boutique");

        CreateProjectDto expected = new CreateProjectDto();
        expected.setName("Boutique");

        when(projectRepository.save(any(Project.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        when(mapper.toCreateProjectDto(any(Project.class))).thenReturn(expected);

        CreateProjectDto result = projectService.createProject(dto);

        ArgumentCaptor<Project> captor = ArgumentCaptor.forClass(Project.class);
        verify(projectRepository).save(captor.capture());
        assertEquals("Boutique", captor.getValue().getName());
        assertSame(expected, result);
    }
}
