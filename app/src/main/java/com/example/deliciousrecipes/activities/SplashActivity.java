package com.example.deliciousrecipes.activities;

import android.os.Bundle;
import android.os.Handler;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.example.deliciousrecipes.R;
import com.example.deliciousrecipes.firebase.AuthManager;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);


        new Handler().postDelayed(() ->{

            Class<?> destination = AuthManager.isLoggedIn()
                    ? MainActivity.class
                    : LoginActivity.class;

                startActivity(new Intent(SplashActivity.this, destination));
                finish();
        }, 2500);



    }
}