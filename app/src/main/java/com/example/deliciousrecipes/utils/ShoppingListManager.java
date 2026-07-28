package com.example.deliciousrecipes.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.deliciousrecipes.db.DatabaseHelper;
import com.example.deliciousrecipes.models.ShoppingItem;

import java.util.ArrayList;
import java.util.List;

public class ShoppingListManager {
    public static int addItems(Context context, List<String> itemNames) {
        SQLiteDatabase db = new DatabaseHelper(context).getWritableDatabase();
        int insertedCount = 0;

        for (String name : itemNames) {
            try {
                ContentValues values = new ContentValues();
                values.put("itemName", name);
                values.put("checked", 0);
                db.insertOrThrow(DatabaseHelper.TABLE_SHOPPING_LIST, null, values);
                insertedCount++;
            } catch (Exception e) {
                Log.e("ShoppingListManager", "Failed to insert item: " + name, e);
            }
        }

        db.close();
        return insertedCount;
    }

    public static void setChecked(Context context, long id, boolean checked) {
        SQLiteDatabase db = new DatabaseHelper(context).getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("checked", checked ? 1 : 0);

        db.update(DatabaseHelper.TABLE_SHOPPING_LIST, values, "id = ?", new String[]{String.valueOf(id)});

        db.close();
    }

    public static void removeItem(Context context, long id) {
        SQLiteDatabase db = new DatabaseHelper(context).getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_SHOPPING_LIST, "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public static void clearChecked(Context context) {
        SQLiteDatabase db = new DatabaseHelper(context).getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_SHOPPING_LIST, "checked = 1", null);
        db.close();
    }

    public static List<ShoppingItem> getAllItems(Context context) {
        List<ShoppingItem> items = new ArrayList<>();

        SQLiteDatabase db = new DatabaseHelper(context).getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_SHOPPING_LIST,
                null, null, null, null, null, "id DESC");

        while (cursor.moveToNext()) {
            items.add(new ShoppingItem(
                    cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                    cursor.getString(cursor.getColumnIndexOrThrow("itemName")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("checked")) == 1
            ));
        }

        cursor.close();
        db.close();
        return items;
    }
}
