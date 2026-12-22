package com.ensa.scrum.service;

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
import com.ensa.scrum.service.contract.IProjectMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
// Business service for assigning, listing, updating, and removing project members.

@Service
@RequiredArgsConstructor
public class ProjectMemberService implements IProjectMemberService {

    private final ProjectMemberRepository repository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final ProjectMemberMapper mapper;

    // Assigns a project role to a user.
    @Override
    @Transactional
    public ResponseProjectMemberDto assignRole(Long projectId, Long userId, ProjectRole role) {
        repository.findByUser_IdAndProject_Id(userId, projectId)
                .ifPresent(member -> {
                    throw new DuplicateResourceException("User is already a member of this project");
                });

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", projectId));

        ProjectMember projectMember = ProjectMember.builder()
                .user(user)
                .project(project)
                .role(role)
                .build();

        return mapper.toResponseProjectMemberDto(repository.save(projectMember));
    }

    // Removes a user from a project role.
    @Override
    @Transactional
    public void unassignRole(Long projectId, Long userId) {
        ProjectMember projectMember = repository.findByUser_IdAndProject_Id(userId, projectId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Project member not found for user " + userId + " in project " + projectId));

        Optional.of(projectMember)
                .filter(member -> member.getRole() == ProjectRole.PRODUCT_OWNER)
                .filter(member -> repository.countByProject_IdAndRole(
                        projectId, ProjectRole.PRODUCT_OWNER) <= 1)
                .ifPresent(member -> {
                    throw new com.ensa.scrum.exception.InvalidOperationException(
                            "A project must keep at least one Product Owner");
                });

        repository.delete(projectMember);
    }

    // Updates a project member role.
    @Override
    @Transactional
    public ResponseProjectMemberDto updateRole(Long projectId, Long userId, ProjectRole role) {
        ProjectMember projectMember = repository.findByUser_IdAndProject_Id(userId, projectId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Project member not found for user " + userId + " in project " + projectId));

        Optional.of(projectMember)
                .filter(member -> member.getRole() == ProjectRole.PRODUCT_OWNER)
                .filter(member -> role != ProjectRole.PRODUCT_OWNER)
                .filter(member -> repository.countByProject_IdAndRole(
                        projectId, ProjectRole.PRODUCT_OWNER) <= 1)
                .ifPresent(member -> {
                    throw new com.ensa.scrum.exception.InvalidOperationException(
                            "A project must keep at least one Product Owner");
                });

        projectMember.setRole(role);
        return mapper.toResponseProjectMemberDto(repository.save(projectMember));
    }

    // Returns the members of a project.
    @Override
    @Transactional(readOnly = true)
    public List<ResponseProjectMemberDto> getMembers(Long projectId) {
        Optional.of(projectId)
                .filter(projectRepository::existsById)
                .orElseThrow(() -> new ResourceNotFoundException("Project", projectId));

        return repository.findAllByProject_Id(projectId).stream()
                .map(mapper::toResponseProjectMemberDto)
                .toList();
    }
}
