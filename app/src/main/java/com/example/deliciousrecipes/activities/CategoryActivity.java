package com.example.deliciousrecipes.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.adapters.RecipeAdapter;
import com.example.deliciousrecipes.models.Recipe;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {

    ListView recipeListView;
    ArrayList<Recipe> recipeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        recipeListView = findViewById(R.id.recipeListView);

        String category = getIntent().getStringExtra("category");
        setTitle(category);
        recipeList = new ArrayList<>();
        recipeList.add(new Recipe(
                "Pancakes",
                "Ingredients:\n- 1 cup flour\n- 1 cup milk\n- 1 egg\n\nInstructions:\n1. Mix ingredients.\n2. Cook 2 min each side.",
                R.drawable.pancakes,
                "Breakfast"
        ));

        recipeList.add(new Recipe(
                "Cheese Omelette",
                "Ingredients:\n- 2 eggs\n- Cheese\n\nInstructions:\n1. Beat eggs.\n2. Cook in pan.\n3. Add cheese.",
                R.drawable.omelette,
                "Breakfast"
        ));
        recipeList.add(new Recipe(
                "French Toast",
                "Ingredients:\n- 2 slices bread\n- 1 egg\n- ¼ cup milk\n- Cinnamon\n- Butter\n\n" +
                        "Instructions:\n1. Mix egg, milk, cinnamon.\n2. Dip bread in mixture.\n3. Fry in butter until golden.\n4. Serve warm.",
                R.drawable.french_toast,
                "Breakfast"
        ));

        recipeList.add(new Recipe(
                "Grilled Chicken",
                "Ingredients:\n- Chicken breast\n- Olive oil\n\nInstructions:\n1. Season chicken.\n2. Grill 6-7 min each side.",
                R.drawable.grilled_chicken,
                "Lunch"
        ));

        recipeList.add(new Recipe(
                "Spaghetti Bolognese",
                "Ingredients:\n- Spaghetti\n- Minced meat\n\nInstructions:\n1. Cook pasta.\n2. Cook meat.\n3. Mix with sauce.",
                R.drawable.spaghetti,
                "Lunch"
        ));
        recipeList.add(new Recipe(
                "Chicken Shawarma Wrap",
                "Ingredients:\n- Cooked chicken strips\n- Garlic sauce\n- Pickles\n- Flatbread\n\nInstructions:\n1. Warm the flatbread.\n2. Add chicken and toppings." +
                        "\n3. Roll tightly.\n4. Grill lightly before serving.",
                R.drawable.shawarma,
                "Lunch"
        ));

        recipeList.add(new Recipe(
                "Beef Steak",
                "Ingredients:\n- Steak\n- Salt\n\nInstructions:\n1. Season steak.\n2. Cook 3-4 min per side.",
                R.drawable.steak,
                "Dinner"
        ));
        recipeList.add(new Recipe(
                "Vegetable Stir Fry",
                "Ingredients:\n- Broccoli\n- Carrots\n- Bell peppers\n- Soy sauce\n- Garlic\n\nInstructions:\n1. Heat oil in wok.\n2. Add vegetables.\n" +
                        "3. Stir fry 5–6 minutes.\n4. Add soy sauce and serve.",
                R.drawable.vegetable_stir_fry,
                "Dinner"
        ));
        recipeList.add(new Recipe(
                "Baked Salmon",
                "Ingredients:\n- Salmon fillet\n- Lemon\n- Olive oil\n- Salt & pepper\n\nInstructions:\n1. Preheat oven to 180°C.\n2. Season salmon.\n" +
                        "3. Bake 15–18 minutes.\n4. Squeeze lemon before serving.",
                R.drawable.salmon,
                "Dinner"
        ));

        recipeList.add(new Recipe(
                "Chocolate Cake",
                "Ingredients:\n- Flour\n- Sugar\n- Cocoa\n\nInstructions:\n1. Mix ingredients.\n2. Bake 35 min.",
                R.drawable.chocolate_cake,
                "Desserts"
        ));
        recipeList.add(new Recipe(
                "Rice Pudding",
                "Ingredients:\n- 1 cup rice\n- 2 cups milk\n- Sugar\n- Vanilla\n\nInstructions:\n1. Cook rice partially.\n2. Add milk and sugar.\n" +
                        "3. Simmer until creamy.\n4. Add vanilla before serving.",
                R.drawable.rice_pudding,
                "Desserts"
        ));
        recipeList.add(new Recipe(
                "Fruit Salad",
                "Ingredients:\n- Apple\n- Banana\n- Orange\n- Strawberries\n- Honey\n\nInstructions:\n1. Chop all fruits.\n2. Mix in bowl.\n" +
                        "3. Add a little honey.\n4. Serve chilled.",
                R.drawable.fruit_salad,
                "Desserts"
        ));
        ArrayList<Recipe> filtered = new ArrayList<>();

        for (Recipe r : recipeList) {
            if (r.getCategory().equals(category)) {
                filtered.add(r);
            }
        }

        RecipeAdapter adapter = new RecipeAdapter(this, filtered);

        recipeListView.setAdapter(adapter);

        recipeListView.setOnItemClickListener((parent, view, position, id) -> {

            Recipe selected = filtered.get(position);

            Intent intent = new Intent(CategoryActivity.this, RecipeDetailsActivity.class);

            intent.putExtra("title", selected.getTitle());
            intent.putExtra("description", selected.getDescription());
            intent.putExtra("image", selected.getImage());

            startActivity(intent);
        });
    }
}