package com.example.sportsnewsapp.model;

import java.io.Serializable;

public class News implements Serializable {
    private String title;
    private String description;
    private int imageResId;
    private String category;

    public News(String title, String description, int imageResId, String category) {
        this.title = title;
        this.description = description;
        this.imageResId = imageResId;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getCategory() {
        return category;
    }
}