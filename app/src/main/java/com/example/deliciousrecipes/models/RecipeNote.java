package com.example.deliciousrecipes.models;

public class RecipeNote {
    private final String recipeId;
    private final String note;
    private final int rating;

    public RecipeNote(String recipeId, String note, int rating) {
        this.recipeId = recipeId;
        this.note = note;
        this.rating = rating;
    }

    public String getRecipeId() { return recipeId; }
    public String getNote() { return note; }
    public int getRating() { return rating; }
}
