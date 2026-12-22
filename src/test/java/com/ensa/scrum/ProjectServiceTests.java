package com.ensa.scrum;

import com.ensa.scrum.dto.project.ProjectDto;
import com.ensa.scrum.dto.project.ResponseProjectDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.entity.ProjectRole;
import com.ensa.scrum.mapper.ProjectMapper;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.service.contract.IProjectMemberService;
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

    @Mock
    ProjectRepository projectRepository;
    @Mock
    ProjectMapper mapper;
    @Mock
    IProjectMemberService projectMemberService;

    @InjectMocks
    ProjectService projectService;

    @Test
    void createProjectSavesAndReturnsDto() {
        ProjectDto dto = new ProjectDto("Boutique");

        ResponseProjectDto expected = new ResponseProjectDto(1L,"Boutique");

        when(projectRepository.save(any(Project.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        when(mapper.toResponseProjectDto(any(Project.class))).thenReturn(expected);

        ResponseProjectDto result = projectService.createProject(dto, 2L);

        ArgumentCaptor<Project> captor = ArgumentCaptor.forClass(Project.class);
        verify(projectRepository).save(captor.capture());
        assertEquals("Boutique", captor.getValue().getName());
        assertSame(expected, result);
        verify(projectMemberService).assignRole(captor.getValue().getId(), 2L,
                ProjectRole.PRODUCT_OWNER);
    }
}
