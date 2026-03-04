package com.example.deliciousrecipes.adapters;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.deliciousrecipes.R;
import java.util.ArrayList;

public class CategoryAdapter extends BaseAdapter {

    private final Activity context;
    private final ArrayList<String> categories;

    public CategoryAdapter(Activity context, ArrayList<String> categories) {
        this.context = context;
        this.categories = categories;
    }

    @Override
    public int getCount() {
        return categories.size();
    }

    @Override
    public Object getItem(int position) {
        return categories.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = context.getLayoutInflater();

        View gridItem = convertView;

        if (gridItem == null) {
            gridItem = inflater.inflate(
                    R.layout.category_item,
                    parent,
                    false
            );
        }

        TextView categoryName =
                gridItem.findViewById(R.id.categoryName);

        categoryName.setText(categories.get(position));

        return gridItem;
    }
}