package com.example.deliciousrecipes.models;

import java.util.ArrayList;
import java.util.List;

public class Recipe {

    private final String id;
    private final String title;
    private final String imageUrl;
    private String description;
    private String category;
    private List<String> ingredients = new ArrayList<>();

    public Recipe(String id, String title, String imageUrl) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
    }

    public Recipe(String id, String title, String imageUrl, String category) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.category = category;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getImageUrl() { return imageUrl; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }

    public void setDescription(String description) { this.description = description; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Recipe recipe = (Recipe) obj;
        return id != null && id.equals(recipe.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
