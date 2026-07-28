package com.example.deliciousrecipes.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.deliciousrecipes.db.DatabaseHelper;
import com.example.deliciousrecipes.firebase.FirestoreFavoritesRepository;
import com.example.deliciousrecipes.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class FavoritesManager {

    public static void addToFavorites(Context context, Recipe recipe) {
        insertLocal(context, recipe);
        FirestoreFavoritesRepository.pushFavorite(recipe);
    }


    public static void removeFromFavorites(Context context, Recipe recipe) {
        SQLiteDatabase db = new DatabaseHelper(context).getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_FAVORITES, "id = ?", new String[]{recipe.getId()});
        db.close();

        FirestoreFavoritesRepository.removeFavorite(recipe.getId());
    }


    public static ArrayList<Recipe> getFavorites(Context context) {
        ArrayList<Recipe> favorites = new ArrayList<>();

        SQLiteDatabase db = new DatabaseHelper(context).getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_FAVORITES,
                null, null, null, null, null, null);

        while (cursor.moveToNext()) {
            Recipe recipe = new Recipe(
                    cursor.getString(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    cursor.getString(cursor.getColumnIndexOrThrow("imageUrl")),
                    cursor.getString(cursor.getColumnIndexOrThrow("category"))
            );
            favorites.add(recipe);
        }

        cursor.close();
        db.close();
        return favorites;
    }

    public static boolean isFavorite(Context context, Recipe recipe) {
        SQLiteDatabase db = new DatabaseHelper(context).getReadableDatabase();

        Cursor cursor = db.query(DatabaseHelper.TABLE_FAVORITES,
                null, "id = ?", new String[]{recipe.getId()},
                null, null, null);

        boolean exists = cursor.getCount() > 0;

        cursor.close();
        db.close();
        return exists;
    }

    public static void syncFromCloud(Context context) {
        FirestoreFavoritesRepository.pullFavorites(new FirestoreFavoritesRepository.FavoritesCallback() {
            @Override
            public void onSuccess(List<Recipe> cloudFavorites) {
                for (Recipe recipe : cloudFavorites) {
                    if (!isFavorite(context, recipe)) {
                        insertLocal(context, recipe);
                    }
                }
            }

            @Override
            public void onError(String message) {

            }
        });
    }

    private static void insertLocal(Context context, Recipe recipe) {
        SQLiteDatabase db = new DatabaseHelper(context).getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("id", recipe.getId());
        values.put("title", recipe.getTitle());
        values.put("imageUrl", recipe.getImageUrl());
        values.put("category", recipe.getCategory());

        db.insertWithOnConflict(DatabaseHelper.TABLE_FAVORITES, null, values,
                SQLiteDatabase.CONFLICT_REPLACE);

        db.close();
    }

}
