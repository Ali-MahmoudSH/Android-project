package com.example.deliciousrecipes.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.adapters.RecipeAdapter;
import com.example.deliciousrecipes.models.Recipe;
import com.example.deliciousrecipes.utils.FavoritesManager;

import java.util.ArrayList;

public class FavoritesActivity extends AppCompatActivity {

    ListView favoritesListView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        favoritesListView = findViewById(R.id.favoritesListView);

        ArrayList<Recipe> favorites = FavoritesManager.getFavorites();

        RecipeAdapter adapter = new RecipeAdapter(this, favorites);
        favoritesListView.setAdapter(adapter);

        favoritesListView.setOnItemClickListener((parent, view, position, id) -> {

            Recipe selected = favorites.get(position);

            Intent intent = new Intent(FavoritesActivity.this, RecipeDetailsActivity.class);

            intent.putExtra("title", selected.getTitle());
            intent.putExtra("description", selected.getDescription());
            intent.putExtra("image", selected.getImage());

            startActivity(intent);
        });
    }
}