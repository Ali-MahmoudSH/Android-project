package com.example.deliciousrecipes.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.GridView;
import com.example.deliciousrecipes.adapters.CategoryAdapter;
import com.example.deliciousrecipes.R;
import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    GridView categoryGrid;
    ArrayList<String> categories;
    Button aboutBtn, favoritesBtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        categoryGrid = findViewById(R.id.categoryGrid);

        aboutBtn = findViewById(R.id.aboutBtn);
        aboutBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AboutActivity.class);
            startActivity(intent);
        });

        favoritesBtn = findViewById(R.id.favoritesBtn);
        favoritesBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });

        categories = new ArrayList<>();
        categories.add("Breakfast");
        categories.add("Lunch");
        categories.add("Dinner");
        categories.add("Desserts");

        CategoryAdapter adapter = new CategoryAdapter(this, categories);
        categoryGrid.setAdapter(adapter);

        categoryGrid.setOnItemClickListener((parent, view, position, id) -> {

            String category = categories.get(position);

            Intent intent = new Intent(HomeActivity.this, CategoryActivity.class);
            intent.putExtra("category", category);

            startActivity(intent);
        });
    }
}