package com.example.car_r;

import android.content.Intent;import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class Splash_screen extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        ImageView logo = findViewById(R.id.splash_logo);

        // Stage 1: Solid color background is visible (default)
        // Stage 2: After 1 second, make the logo appear
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            logo.setVisibility(View.VISIBLE);

            // Stage 3: After 1.5 more seconds, go to Login
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                startActivity(new Intent(Splash_screen.this, Login.class));
                finish();
            }, 1500);

        }, 1000);
    }
}