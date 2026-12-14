package com.ensa.scrum.service;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.UserStory;
import com.ensa.scrum.mapper.UserStoryMapper;
import com.ensa.scrum.service.epic.EpicResolver;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.service.contract.IUserStoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserStoryService implements IUserStoryService {
    private final UserStoryRepository userStoryRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final UserStoryMapper mapper;
    private final List<EpicResolver> epicResolvers;

    @Override
    @Transactional
    public ResponseUserStoryDto create(Long productBacklogId, CreateUserStoryDto dto) {
        // Get the appropriate product backlog
        ProductBacklog productBacklog = productBacklogRepository.findById(productBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Product backlog not found"));

        Epic epic = epicResolvers.stream()
                .filter(resolver -> resolver.supports(dto.epicId()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No epic resolution strategy available"))
                .resolve(productBacklog, dto.epicId());

        // Create the User story
        UserStory userStory = UserStory.builder()
                .title(dto.title())
                .description(dto.description())
                .priority(dto.priority())
                .status("TO_DO")
                .epic(Optional.of(epic))
                .productBacklog(productBacklog)
                .build();

        return mapper.toResponseUserStoryDto(userStoryRepository.save(userStory));
    }
}
