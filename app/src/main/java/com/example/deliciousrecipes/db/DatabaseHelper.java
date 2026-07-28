package com.example.deliciousrecipes.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "delicious_recipes.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_FAVORITES = "favorites";
    public static final String TABLE_SHOPPING_LIST = "shopping_list";
    public static final String TABLE_RECIPE_NOTES = "recipe_notes";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE " + TABLE_FAVORITES + " (" +
                "id TEXT PRIMARY KEY, " +
                "title TEXT, " +
                "imageUrl TEXT, " +
                "category TEXT" +
                ")");

        db.execSQL("CREATE TABLE " + TABLE_SHOPPING_LIST + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "itemName TEXT, " +
                "checked INTEGER DEFAULT 0" +
                ")");

        db.execSQL("CREATE TABLE " + TABLE_RECIPE_NOTES + " (" +
                "recipeId TEXT PRIMARY KEY, " +
                "note TEXT, " +
                "rating INTEGER DEFAULT 0" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORITES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SHOPPING_LIST);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPE_NOTES);
        onCreate(db);
    }
}

