package org.portfolio2.model;

public class Education {
    private  String title;
    private  String institute;
    private String time;
    private String percentage;
    public Education(String title, String institute, String time, String percentage) {
        this.title = title;
        this.institute = institute;
        this.time = time;
        this.percentage = percentage;
    }

    public String getInstitute() {
        return institute;
    }

    public String getPercentage() {
        return percentage;
    }

    public String getTime() {
        return time;
    }

    public String getTitle() {
        return title;
    }
}
