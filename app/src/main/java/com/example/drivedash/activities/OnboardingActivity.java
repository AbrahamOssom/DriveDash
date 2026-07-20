package com.example.drivedash.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.drivedash.MainActivity;
import com.example.drivedash.R;
import com.example.drivedash.adapters.OnboardingAdapter;
import com.example.drivedash.models.OnboardingItem;

import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button buttonNext;
    private Button buttonSkip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        buttonNext = findViewById(R.id.buttonNext);
        buttonSkip = findViewById(R.id.buttonSkip);

        List<OnboardingItem> pages = new ArrayList<>();

        pages.add(
                new OnboardingItem(
                        R.drawable.onboard1,
                        "Find Your Perfect Ride",
                        "Browse premium vehicles for every journey."
                )
        );

        pages.add(
                new OnboardingItem(
                        R.drawable.onboard2,
                        "Book in Minutes",
                        "Reserve your car quickly and easily."
                )
        );

        pages.add(
                new OnboardingItem(
                        R.drawable.onboard3,
                        "Drive With Confidence",
                        "Secure bookings and trusted service."
                )
        );

        OnboardingAdapter adapter = new OnboardingAdapter(pages);
        viewPager.setAdapter(adapter);

        viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {

                    @Override
                    public void onPageSelected(int position) {

                        super.onPageSelected(position);

                        if (position == pages.size() - 1) {
                            buttonNext.setText("Get Started");
                        } else {
                            buttonNext.setText("Next");
                        }
                    }
                }

        );

        buttonNext.setOnClickListener(v -> {

            int currentPage = viewPager.getCurrentItem();

            if(viewPager.getCurrentItem()==2){
                finishOnboarding();
            }else{
                viewPager.setCurrentItem(
                        viewPager.getCurrentItem()+1
                );
            }
        });

        buttonSkip.setOnClickListener(v -> finishOnboarding());
    }

    private void openMainActivity() {

        Intent intent = new Intent(
                OnboardingActivity.this,
                MainActivity.class
        );

        startActivity(intent);
        finish();
    }
    private void finishOnboarding() {

        SharedPreferences preferences =
                getSharedPreferences("DrivePrefs", MODE_PRIVATE);

        SharedPreferences.Editor editor = preferences.edit();

        editor.putBoolean("onboarding_complete", true);

        editor.apply();

        Intent intent = new Intent(
                OnboardingActivity.this,
                LoginActivity.class
        );

        startActivity(intent);

        finish();

    }
}