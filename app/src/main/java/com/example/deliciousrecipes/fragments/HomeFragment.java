package com.example.deliciousrecipes.fragments;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.deliciousrecipes.adapters.CategoryAdapter;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.models.Category;
import com.example.deliciousrecipes.network.MealApiClient;

import java.util.List;

public class HomeFragment extends Fragment {

    RecyclerView categoryRecyclerView;
    ProgressBar loadingSpinner;
    TextView errorText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        categoryRecyclerView = view.findViewById(R.id.categoryRecyclerView);
        loadingSpinner = view.findViewById(R.id.loadingSpinner);
        errorText = view.findViewById(R.id.errorText);
        categoryRecyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));

        loadCategories();

    }

    private void loadCategories() {
        loadingSpinner.setVisibility(View.VISIBLE);
        errorText.setVisibility(View.GONE);
        categoryRecyclerView.setVisibility(View.GONE);
        MealApiClient.fetchCategories(requireContext(), new MealApiClient.CategoriesCallback() {
            @Override
            public void onSuccess(List<Category> categories) {
                if (!isAdded()) return;

                loadingSpinner.setVisibility(View.GONE);
                categoryRecyclerView.setVisibility(View.VISIBLE);

                CategoryAdapter adapter = new CategoryAdapter(categories, category -> {

                    CategoryFragment categoryFragment = CategoryFragment.newInstance(category.getName());
                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fm, categoryFragment)
                            .addToBackStack(null)
                            .commit();
                });
                categoryRecyclerView.setAdapter(adapter);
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