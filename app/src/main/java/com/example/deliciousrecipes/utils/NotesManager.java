package com.example.deliciousrecipes.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.deliciousrecipes.db.DatabaseHelper;
import com.example.deliciousrecipes.models.RecipeNote;
public class NotesManager {

    public static void saveNote(Context context, String recipeId, String note, int rating) {
        SQLiteDatabase db = new DatabaseHelper(context).getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("recipeId", recipeId);
        values.put("note", note);
        values.put("rating", rating);

        db.insertWithOnConflict(DatabaseHelper.TABLE_RECIPE_NOTES, null, values,
                SQLiteDatabase.CONFLICT_REPLACE);

        db.close();
    }

    public static RecipeNote getNote(Context context, String recipeId) {
        SQLiteDatabase db = new DatabaseHelper(context).getReadableDatabase();

        Cursor cursor = db.query(DatabaseHelper.TABLE_RECIPE_NOTES,
                null, "recipeId = ?", new String[]{recipeId},
                null, null, null);

        RecipeNote note = null;
        if (cursor.moveToFirst()) {
            note = new RecipeNote(
                    recipeId,
                    cursor.getString(cursor.getColumnIndexOrThrow("note")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("rating"))
            );
        }

        cursor.close();
        db.close();
        return note;
    }
}
