package com.example.deliciousrecipes.models;

public class Category {
    private final String name;
    private final String thumbnailUrl;

    public Category(String name, String thumbnailUrl) {
        this.name = name;
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getName() { return name; }
    public String getThumbnailUrl() { return thumbnailUrl; }
}
