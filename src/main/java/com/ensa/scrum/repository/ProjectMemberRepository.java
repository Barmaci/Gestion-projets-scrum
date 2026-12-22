package com.ensa.scrum.repository;

import com.ensa.scrum.entity.ProjectMember;
import com.ensa.scrum.entity.ProjectRole;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectMemberRepository extends CrudRepository<ProjectMember, Long> {
    boolean existsByUser_IdAndProject_IdAndRole(Long userId, Long projectId, ProjectRole role);
    Optional<ProjectMember> findByUser_IdAndProject_Id(Long userId, Long projectId);
    List<ProjectMember> findAllByProject_Id(Long projectId);

    long countByProject_IdAndRole(Long projectId, ProjectRole role);
}
