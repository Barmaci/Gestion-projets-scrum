package com.ensa.scrum.mapper;

import com.ensa.scrum.dto.CreateProjectDto;
import com.ensa.scrum.entity.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    public CreateProjectDto toCreateProjectDto(Project project){
        CreateProjectDto createProjectDto = new CreateProjectDto();
        createProjectDto.setName(project.getName());

        return createProjectDto;

    }
}
