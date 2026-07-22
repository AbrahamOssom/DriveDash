package com.example.car_r;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.ArrayList;
import java.util.List;

public class Dashboard extends AppCompatActivity {
    private List<Car> carList;
    private CarAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            }
            return true;
        });

        // 2. Setup Quick Action Buttons (Included Views)
        setupQuickAction(R.id.action_book, "Book a Car", android.R.drawable.ic_menu_directions);
        setupQuickAction(R.id.action_bookings, "My Bookings", android.R.drawable.ic_menu_agenda);
        setupQuickAction(R.id.action_rentals, "My Rentals", android.R.drawable.ic_menu_today);

        View profileAction = findViewById(R.id.action_profile);
        setupQuickAction(R.id.action_profile, "Profile", android.R.drawable.ic_menu_view);
        profileAction.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));

        // 3. RecyclerView
        RecyclerView rv = findViewById(R.id.rv_cars);
        rv.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        carList = new ArrayList<>();
        carList.add(new Car("Toyota Camry", "$45/day", R.drawable.tot_cam));
        carList.add(new Car("Hyundai Tucson", "$60/day", R.drawable.hyndai_tescon));
        carList.add(new Car("Kia Picanto", "$30/day", R.drawable.kia_picanto));
        carList.add(new Car("Tesla Model S", "$150/day", R.drawable.tesla));

        adapter = new CarAdapter(carList, position -> {
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Delete Listing?")
                    .setMessage("Remove this car?")
                    .setPositiveButton("Delete", (d, w) -> {
                        carList.remove(position);
                        adapter.notifyItemRemoved(position);
                    }).setNegativeButton("Cancel", null).show();
        });
        rv.setAdapter(adapter);
    }

    private void setupQuickAction(int includeId, String title, int iconRes) {
        View layout = findViewById(includeId);
        TextView text = layout.findViewById(R.id.action_text);
        ImageView icon = layout.findViewById(R.id.action_icon);
        text.setText(title);
        icon.setImageResource(iconRes);
    }
}