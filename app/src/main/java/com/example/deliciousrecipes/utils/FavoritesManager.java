package com.example.deliciousrecipes.utils;

import com.example.deliciousrecipes.models.Recipe;

import java.util.ArrayList;

public class FavoritesManager {

    private static final ArrayList<Recipe> favorites = new ArrayList<>();


    public static void addToFavorites(Recipe recipe) {
        if (!favorites.contains(recipe)) {
            favorites.add(recipe);
        }
    }

    public static void removeFromFavorites(Recipe recipe) {
        favorites.remove(recipe);
    }

    public static ArrayList<Recipe> getFavorites() {
        return favorites;
    }

    public static boolean isFavorite(Recipe recipe) {
        return favorites.contains(recipe);
    }
}
