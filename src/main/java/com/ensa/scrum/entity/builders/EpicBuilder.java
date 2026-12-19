package com.ensa.scrum.entity.builders;


import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.UserStory;

import java.util.ArrayList;
import java.util.List;

public class EpicBuilder {

    private Long id;
    private String title;
    private String description;
    private ProductBacklog productBacklog;
    private Boolean defaultEpic;
    private List<UserStory> userStories = new ArrayList<>();


    public EpicBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public EpicBuilder title(String title) {
        this.title = title;
        return this;
    }

    public EpicBuilder description(String description) {
        this.description = description;
        return this;
    }

    public EpicBuilder productBacklog(ProductBacklog productBacklog) {
        this.productBacklog = productBacklog;
        return this;
    }

    public EpicBuilder userStories(List<UserStory> userStories) {
        this.userStories = userStories;
        return this;
    }

    public EpicBuilder defaultEpic(Boolean bool){
        this.defaultEpic = bool;
        return this;
    }

    public Epic build() {
        Epic epic = new Epic();
        epic.setId(id);
        epic.setTitle(title);
        epic.setDescription(description);
        epic.setProductBacklog(productBacklog);
        epic.setUserStories(userStories);
        epic.setDefaultEpic(defaultEpic);
        return epic;
    }
}