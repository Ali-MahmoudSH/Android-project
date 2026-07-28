package com.example.deliciousrecipes.adapters;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.models.ShoppingItem;

import java.util.List;

public class ShoppingListRecyclerAdapter extends RecyclerView.Adapter<ShoppingListRecyclerAdapter.ShoppingViewHolder> {

    public interface OnItemActionListener {
        void onCheckedChanged(ShoppingItem item, boolean checked);
        void onDeleteClicked(ShoppingItem item);
    }

    private final List<ShoppingItem> items;
    private final OnItemActionListener listener;

    public ShoppingListRecyclerAdapter(List<ShoppingItem> items, OnItemActionListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ShoppingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.shopping_list_item, parent, false);
        return new ShoppingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ShoppingViewHolder holder, int position) {
        ShoppingItem item = items.get(position);

        holder.itemName.setText(item.getItemName());

        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setChecked(item.isChecked());
        applyCheckedStyle(holder.itemName, item.isChecked());

        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            item.setChecked(isChecked);
            applyCheckedStyle(holder.itemName, isChecked);
            listener.onCheckedChanged(item, isChecked);
        });

        holder.deleteBtn.setOnClickListener(v -> listener.onDeleteClicked(item));
    }

    private void applyCheckedStyle(TextView textView, boolean checked) {
        if (checked) {
            textView.setPaintFlags(textView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ShoppingViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkBox;
        TextView itemName;
        ImageButton deleteBtn;

        ShoppingViewHolder(@NonNull View itemView) {
            super(itemView);
            checkBox = itemView.findViewById(R.id.itemCheckBox);
            itemName = itemView.findViewById(R.id.itemName);
            deleteBtn = itemView.findViewById(R.id.deleteItemBtn);
        }
    }
}