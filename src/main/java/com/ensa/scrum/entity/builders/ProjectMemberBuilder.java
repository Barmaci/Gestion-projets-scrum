package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.Project;
import com.ensa.scrum.entity.ProjectMember;
import com.ensa.scrum.entity.ProjectRole;
import com.ensa.scrum.entity.User;

public class ProjectMemberBuilder {
    private User user;
    private Project project;
    private ProjectRole role;

    public ProjectMemberBuilder user(User user){
        this.user = user;
        return this;
    }

    public ProjectMemberBuilder project(Project project){
        this.project = project;
        return this;
    }

    public ProjectMemberBuilder role(ProjectRole role){
        this.role = role;
        return this;
    }

    public ProjectMember build(){
        ProjectMember member = new ProjectMember();
        member.setProject(project);
        member.setUser(user);
        member.setRole(role);

        return member;
    }

}
