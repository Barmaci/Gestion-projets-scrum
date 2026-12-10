package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.epic.CreateEpicDto;
import com.ensa.scrum.dto.epic.ResponseEpicDto;

public interface IEpicService {
    public ResponseEpicDto createEpic(Long backlogId, CreateEpicDto dto);
}
