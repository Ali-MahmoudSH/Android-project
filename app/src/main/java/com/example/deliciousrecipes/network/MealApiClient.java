package com.example.deliciousrecipes.network;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.deliciousrecipes.models.Category;
import com.example.deliciousrecipes.models.Recipe;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MealApiClient {

    private static final String BASE_URL = "https://www.themealdb.com/api/json/v1/1/";

    public interface CategoriesCallback {
        void onSuccess(List<Category> categories);
        void onError(String message);
    }

    public interface RecipesCallback {
        void onSuccess(List<Recipe> recipes);
        void onError(String message);
    }

    public interface RecipeDetailsCallback {
        void onSuccess(Recipe recipe);
        void onError(String message);
    }

    public static void fetchCategories(Context context, CategoriesCallback callback) {
        String url = BASE_URL + "categories.php";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        List<Category> categories = new ArrayList<>();
                        JSONArray categoriesJson = response.getJSONArray("categories");

                        for (int i = 0; i < categoriesJson.length(); i++) {
                            JSONObject c = categoriesJson.getJSONObject(i);
                            categories.add(new Category(
                                    c.getString("strCategory"),
                                    c.getString("strCategoryThumb")
                            ));
                        }
                        callback.onSuccess(categories);

                    } catch (JSONException e) {
                        callback.onError("Couldn't read the categories from the server.");
                    }
                },
                error -> callback.onError(describeError(error))
        );

        VolleySingleton.getInstance(context).getRequestQueue().add(request);
    }

    public static void fetchRecipesByCategory(Context context, String categoryName, RecipesCallback callback) {
        String url = BASE_URL + "filter.php?c=" + categoryName;

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        List<Recipe> recipes = new ArrayList<>();

                        if (!response.isNull("meals")) {
                            JSONArray mealsJson = response.getJSONArray("meals");

                            for (int i = 0; i < mealsJson.length(); i++) {
                                JSONObject m = mealsJson.getJSONObject(i);
                                recipes.add(new Recipe(
                                        m.getString("idMeal"),
                                        m.getString("strMeal"),
                                        m.getString("strMealThumb"),
                                        categoryName
                                ));
                            }
                        }
                        callback.onSuccess(recipes);

                    } catch (JSONException e) {
                        callback.onError("Couldn't read the recipes from the server.");
                    }
                },
                error -> callback.onError(describeError(error))
        );

        VolleySingleton.getInstance(context).getRequestQueue().add(request);
    }

    public static void searchRecipes(Context context, String query, RecipesCallback callback) {
        String url = BASE_URL + "search.php?s=" + query;

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        List<Recipe> recipes = new ArrayList<>();

                        if (!response.isNull("meals")) {
                            JSONArray mealsJson = response.getJSONArray("meals");

                            for (int i = 0; i < mealsJson.length(); i++) {
                                JSONObject m = mealsJson.getJSONObject(i);
                                recipes.add(new Recipe(
                                        m.getString("idMeal"),
                                        m.getString("strMeal"),
                                        m.getString("strMealThumb"),
                                        m.optString("strCategory", "")
                                ));
                            }
                        }
                        callback.onSuccess(recipes);

                    } catch (JSONException e) {
                        callback.onError("Couldn't read the search results from the server.");
                    }
                },
                error -> callback.onError(describeError(error))
        );

        VolleySingleton.getInstance(context).getRequestQueue().add(request);
    }

    public static void fetchRecipeDetails(Context context, String mealId, RecipeDetailsCallback callback) {
        String url = BASE_URL + "lookup.php?i=" + mealId;

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        if (response.isNull("meals")) {
                            callback.onError("Recipe not found.");
                            return;
                        }

                        JSONObject m = response.getJSONArray("meals").getJSONObject(0);

                        Recipe recipe = new Recipe(
                                m.getString("idMeal"),
                                m.getString("strMeal"),
                                m.getString("strMealThumb"),
                                m.optString("strCategory", "")
                        );

                        recipe.setDescription(buildDescription(m));
                        recipe.setIngredients(extractIngredients(m));
                        callback.onSuccess(recipe);

                    } catch (JSONException e) {
                        callback.onError("Couldn't read the recipe details from the server.");
                    }
                },
                error -> callback.onError(describeError(error))
        );

        VolleySingleton.getInstance(context).getRequestQueue().add(request);
    }

    private static String buildDescription(JSONObject meal) throws JSONException {
        StringBuilder builder = new StringBuilder("Ingredients:\n");

        for (int i = 1; i <= 20; i++) {
            String ingredient = meal.optString("strIngredient" + i, "").trim();
            String measure = meal.optString("strMeasure" + i, "").trim();

            if (!ingredient.isEmpty()) {
                builder.append("- ")
                        .append(measure.isEmpty() ? "" : measure + " ")
                        .append(ingredient)
                        .append("\n");
            }
        }

        builder.append("\nInstructions:\n").append(meal.optString("strInstructions", ""));

        return builder.toString();
    }

    private static List<String> extractIngredients(JSONObject meal) {
        List<String> ingredients = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            String ingredient = meal.optString("strIngredient" + i, "").trim();
            String measure = meal.optString("strMeasure" + i, "").trim();

            if (!ingredient.isEmpty()) {
                ingredients.add((measure.isEmpty() ? "" : measure + " ") + ingredient);
            }
        }

        return ingredients;
    }

    private static String describeError(VolleyError error) {
        if (error.networkResponse == null) {
            return "No internet connection. Please check your network and try again.";
        }
        return "Something went wrong (" + error.networkResponse.statusCode + "). Please try again.";
    }
}
