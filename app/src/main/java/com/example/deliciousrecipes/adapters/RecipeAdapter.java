package com.example.deliciousrecipes.adapters;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.deliciousrecipes.models.Recipe;
import com.example.deliciousrecipes.R;
import java.util.List;

public class RecipeAdapter extends ArrayAdapter<Recipe> {

    private final Activity context;
    private final List<Recipe> recipeList;

    public RecipeAdapter(Activity context, List<Recipe> recipeList) {
        super(context, R.layout.recipe_item, recipeList);
        this.context = context;
        this.recipeList = recipeList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View listItemView = convertView;
        if (listItemView == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            listItemView = inflater.inflate(R.layout.recipe_item, parent, false);
        }
        ImageView image = listItemView.findViewById(R.id.recipeImage);
        TextView title = listItemView.findViewById(R.id.recipeTitle);
        TextView description = listItemView.findViewById(R.id.recipeDescription);

        Recipe recipe = recipeList.get(position);

        image.setImageResource(recipe.getImage());
        title.setText(recipe.getTitle());
        description.setText(recipe.getDescription());

        return listItemView;
    }
}
