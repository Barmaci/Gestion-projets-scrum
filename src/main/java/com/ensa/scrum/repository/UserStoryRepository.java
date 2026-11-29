package com.ensa.scrum.repository;

import com.ensa.scrum.entity.UserStory;
import org.springframework.data.repository.CrudRepository;

public interface UserStoryRepository extends CrudRepository<UserStory, Long> {
}
