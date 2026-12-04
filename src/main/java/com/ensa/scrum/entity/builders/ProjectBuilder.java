package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.Project;

public class ProjectBuilder {

    private String name;

    public ProjectBuilder name( String name){
        this.name = name;
        return this;
    }

    public Project build(){
        Project project = new Project();
        project.setName( name );
        return project;
    }
}
