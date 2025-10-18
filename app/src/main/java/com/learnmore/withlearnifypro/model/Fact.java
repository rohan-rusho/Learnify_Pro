package com.learnmore.withlearnifypro.model;

public class Fact {
    private int id;
    private String title;
    private String category;
    private String description;

    public Fact(int id, String title, String category, String description) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }
}
