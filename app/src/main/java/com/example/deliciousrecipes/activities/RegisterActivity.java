package com.example.deliciousrecipes.activities;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.firebase.AuthManager;

public class RegisterActivity extends AppCompatActivity {

    EditText nameEditText, emailEditText, passwordEditText, confirmPasswordEditText;
    Button createAccountBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        nameEditText = findViewById(R.id.nameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);

        createAccountBtn = findViewById(R.id.createAccountBtn);

        createAccountBtn.setOnClickListener(v ->{
            String name = nameEditText.getText().toString();
            String email = emailEditText.getText().toString();
            String password = passwordEditText.getText().toString();
            String confirm = confirmPasswordEditText.getText().toString();

            if(TextUtils.isEmpty(name)){
                nameEditText.setError("Enter your name");
                return;
            }

            if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                emailEditText.setError("Enter valid email");
                return;
            }

            if(password.length() < 6){
                passwordEditText.setError("Password must be 6+ chars");
                return;
            }

            if(!password.equals(confirm)){
                confirmPasswordEditText.setError("Passwords not match");
                return;
            }

            createAccountBtn.setEnabled(false);

            AuthManager.register(name, email, password, new AuthManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(RegisterActivity.this,
                            "Account Created Successfully!",
                            Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                    finishAffinity();
                }

                @Override
                public void onError(String message) {
                    createAccountBtn.setEnabled(true);
                    Toast.makeText(RegisterActivity.this, message, Toast.LENGTH_LONG).show();
                }
            });

        });

    }
}