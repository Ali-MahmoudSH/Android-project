package com.example.deliciousrecipes.firebase;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;


public class AuthManager {

    public interface AuthCallback {
        void onSuccess();
        void onError(String message);
    }

    public static FirebaseAuth getAuth() {
        return FirebaseAuth.getInstance();
    }

    public static boolean isLoggedIn() {
        return getAuth().getCurrentUser() != null;
    }

    public static String getCurrentUserEmail() {
        FirebaseUser user = getAuth().getCurrentUser();
        return user != null ? user.getEmail() : null;
    }

    public static String getCurrentUserName() {
        FirebaseUser user = getAuth().getCurrentUser();
        return (user != null && user.getDisplayName() != null) ? user.getDisplayName() : "";
    }

    public static void updateDisplayName(String name, AuthCallback callback) {
        FirebaseUser user = getAuth().getCurrentUser();
        if (user == null) {
            callback.onError("You're not logged in.");
            return;
        }

        UserProfileChangeRequest profileUpdate =
                new UserProfileChangeRequest.Builder()
                        .setDisplayName(name)
                        .build();

        user.updateProfile(profileUpdate)
                .addOnSuccessListener(unused -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onError(describeError(e)));
    }

    public static void register(String name, String email, String password, AuthCallback callback) {
        getAuth().createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {

                    FirebaseUser user = authResult.getUser();
                    if (user == null) {
                        callback.onSuccess();
                        return;
                    }


                    UserProfileChangeRequest profileUpdate =
                            new UserProfileChangeRequest.Builder()
                                    .setDisplayName(name)
                                    .build();

                    user.updateProfile(profileUpdate)
                            .addOnCompleteListener(task -> callback.onSuccess());
                })
                .addOnFailureListener(e -> callback.onError(describeError(e)));
    }

    public static void login(String email, String password, AuthCallback callback) {
        getAuth().signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onError(describeError(e)));
    }

    public static void logout() {
        getAuth().signOut();
    }


    private static String describeError(Exception e) {
        String message = e.getMessage();
        return message != null ? message : "Something went wrong. Please try again.";
    }
}