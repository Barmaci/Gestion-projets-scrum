package com.ensa.scrum.auth.service;

import com.ensa.scrum.entity.ProjectRole;
import com.ensa.scrum.repository.ProjectMemberRepository;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
// Project-aware authorization checks used by controller security expressions.

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProjectAuthorizationService {

    private final ProjectMemberRepository repository;
    private final ProductBacklogRepository productBacklogRepository;
    private final UserStoryRepository userStoryRepository;

    // Checks an authorization condition.
    public boolean hasRole(Long userId, Long projectId, ProjectRole role){
        return repository.existsByUser_IdAndProject_IdAndRole(userId, projectId, role);
    }

    // Checks an authorization condition.
    public boolean isMember(Long userId, Long projectId) {
        return repository.findByUser_IdAndProject_Id(userId, projectId).isPresent();
    }

    // Checks an authorization condition.
    public boolean isMemberForBacklog(Long userId, Long backlogId) {
        return productBacklogRepository.findById(backlogId)
                .map(backlog -> isMember(userId, backlog.getProject().getId()))
                .orElse(false);
    }

    // Checks an authorization condition.
    public boolean hasRoleInBacklog(Long userId, Long backlogId, ProjectRole role) {
        return productBacklogRepository.findById(backlogId)
                .map(backlog -> hasRole(userId, backlog.getProject().getId(), role))
                .orElse(false);
    }

    // Checks an authorization condition.
    public boolean hasRoleForUserStory(Long userId, Long userStoryId, ProjectRole role) {
        return userStoryRepository.findById(userStoryId)
                .map(story -> story.getEpic().getProductBacklog().getProject().getId())
                .map(projectId -> hasRole(userId, projectId, role))
                .orElse(false);
    }
}
