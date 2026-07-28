package com.example.deliciousrecipes.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.adapters.RecipeAdapter;
import com.example.deliciousrecipes.models.Recipe;
import com.example.deliciousrecipes.network.MealApiClient;
import java.util.List;

public class CategoryFragment extends Fragment {

    private static final String ARG_CATEGORY = "category";

    RecyclerView recipeRecyclerView;
    ProgressBar loadingSpinner;
    TextView categoryTitle, errorText;
    String category;

    public static CategoryFragment newInstance(String category) {
        CategoryFragment fragment = new CategoryFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_category, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recipeRecyclerView = view.findViewById(R.id.recipeRecyclerView);
        categoryTitle = view.findViewById(R.id.categoryTitle);
        loadingSpinner = view.findViewById(R.id.loadingSpinner);
        errorText = view.findViewById(R.id.errorText);
        recipeRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        category = getArguments() != null ? getArguments().getString(ARG_CATEGORY) : "";
        categoryTitle.setText(category);

        loadRecipes();
    }
    private void loadRecipes() {
        loadingSpinner.setVisibility(View.VISIBLE);
        errorText.setVisibility(View.GONE);
        recipeRecyclerView.setVisibility(View.GONE);

        MealApiClient.fetchRecipesByCategory(requireContext(), category, new MealApiClient.RecipesCallback() {
            @Override
            public void onSuccess(List<Recipe> recipes) {
                if (!isAdded()) return;

                loadingSpinner.setVisibility(View.GONE);
                recipeRecyclerView.setVisibility(View.VISIBLE);

                RecipeAdapter adapter = new RecipeAdapter(recipes, selected -> {

                    RecipeDetailsFragment detailsFragment = RecipeDetailsFragment.newInstance(selected.getId());

                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fm, detailsFragment)
                            .addToBackStack(null)
                            .commit();
                });

                recipeRecyclerView.setAdapter(adapter);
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
}
