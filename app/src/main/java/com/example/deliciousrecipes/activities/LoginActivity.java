package com.example.deliciousrecipes.activities;

import android.os.Bundle;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.firebase.AuthManager;
import com.example.deliciousrecipes.utils.FavoritesManager;

public class LoginActivity extends AppCompatActivity {

    EditText emailEditText, passwordEditText;
    Button loginBtn, registerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailEditText = findViewById(R.id.username);
        passwordEditText = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);
        registerBtn = findViewById(R.id.registerBtn);

        loginBtn.setOnClickListener(v -> {

            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString();

            if (TextUtils.isEmpty(email)) {
                emailEditText.setError("Enter your email");
                return;
            }
            if (TextUtils.isEmpty(password)) {
                passwordEditText.setError("Enter your password");
                return;
            }

            loginBtn.setEnabled(false);

            AuthManager.login(email, password, new AuthManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

                    FavoritesManager.syncFromCloud(LoginActivity.this);

                    startActivity(new Intent(LoginActivity.this, MainActivity.class));

                    finish();
                }

                @Override
                public void onError(String message) {
                    loginBtn.setEnabled(true);
                    Toast.makeText(LoginActivity.this, message, Toast.LENGTH_LONG).show();
                }
            });
        });

        registerBtn.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);

        });
    }
}