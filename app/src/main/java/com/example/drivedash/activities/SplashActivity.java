package com.example.drivedash.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.content.sharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

import com.example.drivedash.activities.OnboardingActivity;
import com.example.drivedash.R;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if(getSupportActionBar()!= null){
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            Intent intent = new Intent(
                    SplashActivity.this,
                    OnboardingActivity.class
            );

            startActivity(intent);
            finish();

        }, SPLASH_DELAY);
    }
}