package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.Project;

public class ProductBacklogBuilder {
    private String name;
    private Project project;

    public ProductBacklogBuilder name(String name){
        this.name = name;
        return this;
    }

    public ProductBacklogBuilder project(Project project){
        this.project = project;
        return this;
    }

    public ProductBacklog build(){
        ProductBacklog backlog = new ProductBacklog();
        backlog.setName(name);
        backlog.setProject(project);
        return  backlog;
    }

}
