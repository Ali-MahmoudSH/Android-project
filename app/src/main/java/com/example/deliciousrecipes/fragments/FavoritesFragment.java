package com.example.deliciousrecipes.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.adapters.RecipeAdapter;
import com.example.deliciousrecipes.models.Recipe;
import com.example.deliciousrecipes.utils.FavoritesManager;
import java.util.ArrayList;

public class FavoritesFragment extends Fragment {

    RecyclerView favoritesRecyclerView;
    RecipeAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        favoritesRecyclerView = view.findViewById(R.id.favoritesRecyclerView);
        favoritesRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        ArrayList<Recipe> favorites = FavoritesManager.getFavorites(requireContext());

        adapter = new RecipeAdapter(favorites, selected -> {

            RecipeDetailsFragment detailsFragment = RecipeDetailsFragment.newInstance(selected.getId());

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fm, detailsFragment)
                    .addToBackStack(null)
                    .commit();
        });

        favoritesRecyclerView.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.refresh();
        }
    }
}