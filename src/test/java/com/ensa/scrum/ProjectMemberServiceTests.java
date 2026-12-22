package com.ensa.scrum;

import com.ensa.scrum.dto.projectmember.ResponseProjectMemberDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.entity.ProjectMember;
import com.ensa.scrum.entity.ProjectRole;
import com.ensa.scrum.entity.User;
import com.ensa.scrum.exception.DuplicateResourceException;
import com.ensa.scrum.exception.ResourceNotFoundException;
import com.ensa.scrum.mapper.ProjectMemberMapper;
import com.ensa.scrum.repository.ProjectMemberRepository;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.repository.UserRepository;
import com.ensa.scrum.service.ProjectMemberService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectMemberServiceTests {

    @Mock
    private ProjectMemberRepository projectMemberRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private ProjectRepository projectRepository;
    @Mock
    private ProjectMemberMapper mapper;

    @InjectMocks
    private ProjectMemberService service;

    @Test
    void assignRoleSavesAndMapsMember() {
        Long projectId = 10L;
        Long userId = 20L;
        User user = new User();
        Project project = new Project();
        ResponseProjectMemberDto expected = new ResponseProjectMemberDto(
                1L, userId, "Ada", "ada@example.com", projectId, ProjectRole.DEVELOPER);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));
        when(projectMemberRepository.save(any(ProjectMember.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(mapper.toResponseProjectMemberDto(any(ProjectMember.class))).thenReturn(expected);

        ResponseProjectMemberDto result = service.assignRole(projectId, userId, ProjectRole.DEVELOPER);

        ArgumentCaptor<ProjectMember> memberCaptor = ArgumentCaptor.forClass(ProjectMember.class);
        verify(projectMemberRepository).save(memberCaptor.capture());
        ProjectMember savedMember = memberCaptor.getValue();
        assertSame(user, savedMember.getUser());
        assertSame(project, savedMember.getProject());
        assertEquals(ProjectRole.DEVELOPER, savedMember.getRole());
        assertSame(expected, result);
    }

    @Test
    void assignRoleRejectsAnExistingMember() {
        when(projectMemberRepository.findByUser_IdAndProject_Id(20L, 10L))
                .thenReturn(Optional.of(new ProjectMember()));

        assertThrows(DuplicateResourceException.class,
                () -> service.assignRole(10L, 20L, ProjectRole.DEVELOPER));
    }

    @Test
    void unassignRoleDeletesTheExistingMembership() {
        ProjectMember member = new ProjectMember();
        when(projectMemberRepository.findByUser_IdAndProject_Id(20L, 10L))
                .thenReturn(Optional.of(member));

        service.unassignRole(10L, 20L);

        verify(projectMemberRepository).delete(member);
    }

    @Test
    void unassignRoleFailsWhenMembershipDoesNotExist() {
        when(projectMemberRepository.findByUser_IdAndProject_Id(20L, 10L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.unassignRole(10L, 20L));
    }
}
