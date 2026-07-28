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
import android.widget.Button;
import android.widget.TextView;

import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.adapters.ShoppingListRecyclerAdapter;
import com.example.deliciousrecipes.models.ShoppingItem;
import com.example.deliciousrecipes.utils.ShoppingListManager;

import java.util.List;

public class ShoppingListFragment extends Fragment {

    RecyclerView shoppingListRecyclerView;
    TextView emptyText;
    Button clearCheckedBtn;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_shopping_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        shoppingListRecyclerView = view.findViewById(R.id.shoppingListRecyclerView);
        emptyText = view.findViewById(R.id.emptyText);
        clearCheckedBtn = view.findViewById(R.id.clearCheckedBtn);

        shoppingListRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        clearCheckedBtn.setOnClickListener(v -> {
            ShoppingListManager.clearChecked(requireContext());
            loadItems();
        });

        loadItems();
    }

    private void loadItems() {
        List<ShoppingItem> items = ShoppingListManager.getAllItems(requireContext());

        if (items.isEmpty()) {
            shoppingListRecyclerView.setVisibility(View.GONE);
            emptyText.setVisibility(View.VISIBLE);
            return;
        }

        shoppingListRecyclerView.setVisibility(View.VISIBLE);
        emptyText.setVisibility(View.GONE);

        ShoppingListRecyclerAdapter adapter = new ShoppingListRecyclerAdapter(items,
                new ShoppingListRecyclerAdapter.OnItemActionListener() {
                    @Override
                    public void onCheckedChanged(ShoppingItem item, boolean checked) {
                        ShoppingListManager.setChecked(requireContext(), item.getId(), checked);
                    }

                    @Override
                    public void onDeleteClicked(ShoppingItem item) {
                        ShoppingListManager.removeItem(requireContext(), item.getId());
                        loadItems();
                    }
                });

        shoppingListRecyclerView.setAdapter(adapter);
    }
}