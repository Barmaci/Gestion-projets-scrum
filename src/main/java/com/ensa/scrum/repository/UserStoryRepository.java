package com.ensa.scrum.repository;

import com.ensa.scrum.entity.UserStory;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserStoryRepository extends CrudRepository<UserStory, Long> {
    List<UserStory> findByProductBacklogId(Long productBacklogId);
    List<UserStory> findBySprintBacklogId(Long sprintBacklogId);
    List<UserStory> findByProductBacklogIdAndEpicIsNull(Long productBacklogId);

    @Modifying
    @Query("update UserStory u set u.sprintBacklog = null where u.id = :userStoryId")
    void unassignFromSprint(@Param("userStoryId") Long userStoryId);
}
