package com.example.deliciousrecipes.firebase;

import com.example.deliciousrecipes.models.Recipe;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FirestoreFavoritesRepository {
    public interface FavoritesCallback {
        void onSuccess(List<Recipe> favorites);
        void onError(String message);
    }

    private static CollectionReference favoritesCollection() {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        return FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .collection("favorites");
    }

    public static void pushFavorite(Recipe recipe) {
        if (!AuthManager.isLoggedIn()) return;

        Map<String, Object> data = new HashMap<>();
        data.put("id", recipe.getId());
        data.put("title", recipe.getTitle());
        data.put("imageUrl", recipe.getImageUrl());
        data.put("category", recipe.getCategory());

        favoritesCollection().document(recipe.getId()).set(data);
    }

    public static void removeFavorite(String recipeId) {
        if (!AuthManager.isLoggedIn()) return;
        favoritesCollection().document(recipeId).delete();
    }

    public static void pullFavorites(FavoritesCallback callback) {
        if (!AuthManager.isLoggedIn()) {
            callback.onSuccess(new ArrayList<>());
            return;
        }

        favoritesCollection().get()
                .addOnSuccessListener(querySnapshot -> {
                    List<Recipe> favorites = new ArrayList<>();

                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        favorites.add(new Recipe(
                                doc.getString("id"),
                                doc.getString("title"),
                                doc.getString("imageUrl"),
                                doc.getString("category")
                        ));
                    }

                    callback.onSuccess(favorites);
                })
                .addOnFailureListener(e -> callback.onError("Couldn't sync favorites from the cloud."));
    }
}
