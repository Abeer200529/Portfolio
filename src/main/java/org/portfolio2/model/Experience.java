package org.portfolio2.model;
public class Experience {

    private String title;
    private String companyName;
    private String duration;
    private String description;

    public Experience(String title, String companyName, String duration, String description) {
        this.title = title;
        this.companyName = companyName;
        this.duration = duration;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getDuration() {
        return duration;
    }

    public String getDescription() {
        return description;
    }
}
