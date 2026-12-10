package com.ensa.scrum.service;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.UserStory;
import com.ensa.scrum.mapper.UserStoryMapper;
import com.ensa.scrum.repository.EpicRepository;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.service.contract.IUserStoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserStoryService implements IUserStoryService {
    private final UserStoryRepository userStoryRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicRepository epicRepository;
    private final UserStoryMapper mapper;

    @Override
    @Transactional
    public ResponseUserStoryDto create(Long productBacklogId, CreateUserStoryDto dto) {
        ProductBacklog productBacklog = productBacklogRepository.findById(productBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Product backlog not found"));

        var epic = Optional.ofNullable(dto.epicId())
                .flatMap(epicRepository::findById)
                .filter(value -> value.getProductBacklog().getId().equals(productBacklogId));

        UserStory userStory = UserStory.builder()
                .title(dto.title())
                .description(dto.description())
                .priority(dto.priority())
                .status("TO_DO")
                .epic(epic)
                .productBacklog(productBacklog)
                .build();

        Optional.ofNullable(dto.epicId())
                .filter(epicId -> epic.isEmpty())
                .ifPresent(epicId -> {
                    throw new IllegalArgumentException("Epic not found in this product backlog");
                });

        return mapper.toResponseUserStoryDto(userStoryRepository.save(userStory));
    }
}
