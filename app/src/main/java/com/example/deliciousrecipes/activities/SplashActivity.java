package com.example.deliciousrecipes.activities;

import android.os.Bundle;
import android.os.Handler;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.ImageView;
import com.example.deliciousrecipes.R;

public class SplashActivity extends AppCompatActivity {
    ImageView logo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        logo = findViewById(R.id.logo);

        new Handler().postDelayed(() ->{

                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                finish();
        }, 2500);



    }
}