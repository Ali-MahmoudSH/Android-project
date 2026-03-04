package com.example.deliciousrecipes.models;

public class Recipe {
    private final String title;
    private final String description;
    private final int image;
    private String category;

    public Recipe(String title, String description, int image) {
        this.title = title;
        this.description = description;
        this.image = image;
    }

    public Recipe(String title, String description, int image, String category) {
        this.title = title;
        this.description = description;
        this.image = image;
        this.category = category;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getImage() { return image; }
    public String getCategory() {return category;}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Recipe recipe = (Recipe) obj;
        return title.equals(recipe.title) && description.equals(recipe.description) && image == recipe.image;
    }
}
