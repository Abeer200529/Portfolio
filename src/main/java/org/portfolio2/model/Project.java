package org.portfolio2.model;

public class Project {

    private String id;
    private String title;
    private String description;
    private String techStack;

    public Project(String id, String title, String description, String techStack) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.techStack = techStack;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getTechStack() {
        return techStack;
    }
}