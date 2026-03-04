package com.example.deliciousrecipes.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.models.Recipe;
import com.example.deliciousrecipes.utils.FavoritesManager;

public class RecipeDetailsActivity extends AppCompatActivity {

    ImageView detailsImage;
    TextView detailsTitle, detailsDescription;
    Recipe currentRecipe;
    ImageButton favoriteStarBtn;
    boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_details);

        detailsImage = findViewById(R.id.detailsImage);
        detailsTitle = findViewById(R.id.detailsTitle);
        detailsDescription = findViewById(R.id.detailsDescription);
        favoriteStarBtn = findViewById(R.id.favoriteStarBtn);

        Intent intent = getIntent();

        String title = intent.getStringExtra("title");
        String description = intent.getStringExtra("description");
        int image = intent.getIntExtra("image", 0);

        detailsTitle.setText(title);
        detailsDescription.setText(description);
        detailsImage.setImageResource(image);

        currentRecipe = new Recipe(title, description, image);

        if (FavoritesManager.isFavorite(currentRecipe)) {
            isFavorite = true;
            favoriteStarBtn.setImageResource(R.drawable.star_filled);
        }

        favoriteStarBtn.setOnClickListener(v -> {



            if(!isFavorite){

                FavoritesManager.addToFavorites(currentRecipe);
                favoriteStarBtn.setImageResource(R.drawable.star_filled);
                isFavorite = true;

                Toast.makeText(this, "Added to Favorites", Toast.LENGTH_SHORT).show();

            } else {

                FavoritesManager.removeFromFavorites(currentRecipe);
                favoriteStarBtn.setImageResource(R.drawable.star_border);
                isFavorite = false;

                Toast.makeText(this, "Removed from Favorites", Toast.LENGTH_SHORT).show();
            }
        });
    }
}