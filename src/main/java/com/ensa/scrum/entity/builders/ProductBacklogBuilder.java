package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.Project;

public class ProductBacklogBuilder {
    private String name;
    private Project project;

    public ProductBacklogBuilder nom( String name ){
        this.name = name;
        return this;
    }

    public ProductBacklogBuilder project(Project project){
        this.project = project;
        return this;
    }

    public ProductBacklog build(){
        ProductBacklog backlog = new ProductBacklog();
        backlog.setNom(name);
        backlog.setProject(project);
        return  backlog;
    }

}
