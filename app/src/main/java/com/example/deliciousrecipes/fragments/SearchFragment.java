package com.example.deliciousrecipes.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.adapters.RecipeAdapter;
import com.example.deliciousrecipes.models.Recipe;
import com.example.deliciousrecipes.network.MealApiClient;
import java.util.List;

public class SearchFragment extends Fragment {

    EditText searchEditText;
    Button searchBtn;
    RecyclerView searchResultsRecyclerView;
    ProgressBar loadingSpinner;
    TextView messageText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        searchEditText = view.findViewById(R.id.searchEditText);
        searchBtn = view.findViewById(R.id.searchBtn);
        searchResultsRecyclerView = view.findViewById(R.id.searchResultsRecyclerView);
        loadingSpinner = view.findViewById(R.id.loadingSpinner);
        messageText = view.findViewById(R.id.messageText);

        searchResultsRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        searchBtn.setOnClickListener(v -> performSearch());

        searchEditText.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH
                    || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                performSearch();
                return true;
            }
            return false;
        });
    }

    private void performSearch() {
        String query = searchEditText.getText().toString().trim();

        if (query.isEmpty()) {
            return;
        }

        loadingSpinner.setVisibility(View.VISIBLE);
        messageText.setVisibility(View.GONE);
        searchResultsRecyclerView.setVisibility(View.GONE);

        MealApiClient.searchRecipes(requireContext(), query, new MealApiClient.RecipesCallback() {
            @Override
            public void onSuccess(List<Recipe> recipes) {
                if (!isAdded()) return;

                loadingSpinner.setVisibility(View.GONE);

                if (recipes.isEmpty()) {
                    messageText.setText(getString(R.string.no_results, query));
                    messageText.setVisibility(View.VISIBLE);
                    return;
                }

                searchResultsRecyclerView.setVisibility(View.VISIBLE);

                RecipeAdapter adapter = new RecipeAdapter(recipes, selected -> {

                    RecipeDetailsFragment detailsFragment = RecipeDetailsFragment.newInstance(selected.getId());

                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fm, detailsFragment)
                            .addToBackStack(null)
                            .commit();
                });

                searchResultsRecyclerView.setAdapter(adapter);
            }

            @Override
            public void onError(String message) {
                if (!isAdded()) return;

                loadingSpinner.setVisibility(View.GONE);
                messageText.setText(message);
                messageText.setVisibility(View.VISIBLE);
            }
        });
    }
}