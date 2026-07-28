package com.example.deliciousrecipes.fragments;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.models.Recipe;
import com.example.deliciousrecipes.models.RecipeNote;
import com.example.deliciousrecipes.network.MealApiClient;
import com.example.deliciousrecipes.utils.FavoritesManager;
import com.example.deliciousrecipes.utils.NotesManager;
import com.example.deliciousrecipes.utils.ShoppingListManager;

import java.util.List;

public class RecipeDetailsFragment extends Fragment {

    private static final String ARG_MEAL_ID = "mealId";
    ImageView detailsImage;
    TextView detailsTitle, detailsDescription, errorText;
    ProgressBar loadingSpinner;
    Button addToShoppingListBtn, saveNoteBtn;
    RatingBar ratingBar;
    EditText noteEditText;
    View detailsContentGroup;
    String mealId;
    Recipe currentRecipe;
    ImageButton favoriteStarBtn;
    boolean isFavorite = false;

    public static RecipeDetailsFragment newInstance(String mealId) {
        RecipeDetailsFragment fragment = new RecipeDetailsFragment();
        Bundle args = new Bundle();
        args.putString(ARG_MEAL_ID, mealId);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_recipe_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        detailsImage = view.findViewById(R.id.detailsImage);
        detailsTitle = view.findViewById(R.id.detailsTitle);
        detailsDescription = view.findViewById(R.id.detailsDescription);
        favoriteStarBtn = view.findViewById(R.id.favoriteStarBtn);
        loadingSpinner = view.findViewById(R.id.loadingSpinner);
        errorText = view.findViewById(R.id.errorText);
        addToShoppingListBtn = view.findViewById(R.id.addToShoppingListBtn);
        saveNoteBtn = view.findViewById(R.id.saveNoteBtn);
        ratingBar = view.findViewById(R.id.ratingBar);
        noteEditText = view.findViewById(R.id.noteEditText);
        detailsContentGroup = view.findViewById(R.id.detailsContentGroup);

        mealId = getArguments() != null ? getArguments().getString(ARG_MEAL_ID) : null;

        favoriteStarBtn.setVisibility(View.GONE);

        loadRecipeDetails();
    }

    private void loadRecipeDetails() {
        loadingSpinner.setVisibility(View.VISIBLE);
        errorText.setVisibility(View.GONE);
        detailsContentGroup.setVisibility(View.GONE);

        MealApiClient.fetchRecipeDetails(requireContext(), mealId, new MealApiClient.RecipeDetailsCallback() {
            @Override
            public void onSuccess(Recipe recipe) {
                if (!isAdded()) return;

                currentRecipe = recipe;

                loadingSpinner.setVisibility(View.GONE);
                detailsContentGroup.setVisibility(View.VISIBLE);
                favoriteStarBtn.setVisibility(View.VISIBLE);

                detailsTitle.setText(recipe.getTitle());
                detailsDescription.setText(recipe.getDescription());

                Glide.with(requireContext())
                        .load(recipe.getImageUrl())
                        .placeholder(R.drawable.ic_launcher_background)
                        .centerCrop()
                        .into(detailsImage);

                if (FavoritesManager.isFavorite(requireContext(), currentRecipe)) {
                    isFavorite = true;
                    favoriteStarBtn.setImageResource(R.drawable.star_filled);
                }

                favoriteStarBtn.setOnClickListener(v -> {

                    if (!isFavorite) {

                        FavoritesManager.addToFavorites(requireContext(), currentRecipe);
                        favoriteStarBtn.setImageResource(R.drawable.star_filled);
                        isFavorite = true;

                        Toast.makeText(requireContext(), "Added to Favorites", Toast.LENGTH_SHORT).show();

                    } else {

                        FavoritesManager.removeFromFavorites(requireContext(), currentRecipe);
                        favoriteStarBtn.setImageResource(R.drawable.star_border);
                        isFavorite = false;

                        Toast.makeText(requireContext(), "Removed from Favorites", Toast.LENGTH_SHORT).show();
                    }
                });

                addToShoppingListBtn.setOnClickListener(v -> {

                    List<String> ingredients = currentRecipe.getIngredients();

                    if (ingredients.isEmpty()) {
                        Toast.makeText(requireContext(), R.string.no_ingredients_found, Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int addedCount = ShoppingListManager.addItems(requireContext(), ingredients);

                    if (addedCount == 0) {
                        Toast.makeText(requireContext(), R.string.shopping_list_add_error, Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(requireContext(),
                                getString(R.string.shopping_list_items_added, addedCount),
                                Toast.LENGTH_SHORT).show();
                    }
                });

                RecipeNote existingNote = NotesManager.getNote(requireContext(), currentRecipe.getId());

                if (existingNote != null) {
                    noteEditText.setText(existingNote.getNote());
                    ratingBar.setRating(existingNote.getRating());
                }

                saveNoteBtn.setOnClickListener(v -> {
                    saveNoteAndRating();
                    Toast.makeText(requireContext(), R.string.note_saved, Toast.LENGTH_SHORT).show();
                });

                ratingBar.setOnRatingBarChangeListener((rb, rating, fromUser) -> {
                    if (fromUser) {
                        saveNoteAndRating();
                        Toast.makeText(requireContext(), R.string.rating_saved, Toast.LENGTH_SHORT).show();
                    }
                });
            }

            @Override
            public void onError(String message) {
                if (!isAdded()) return;

                loadingSpinner.setVisibility(View.GONE);
                errorText.setVisibility(View.VISIBLE);
                errorText.setText(message);
            }
        });
    }

    private void saveNoteAndRating() {
        NotesManager.saveNote(
                requireContext(),
                currentRecipe.getId(),
                noteEditText.getText().toString(),
                (int) ratingBar.getRating()
        );
    }
}
