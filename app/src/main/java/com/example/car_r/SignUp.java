package com.example.car_r;

import android.content.Intent;import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SignUp extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        EditText etName = findViewById(R.id.et_fullname);
        EditText etEmail = findViewById(R.id.et_signup_email);
        EditText etPhone = findViewById(R.id.et_phone);
        EditText etPass = findViewById(R.id.et_signup_password);
        CheckBox cbTerms = findViewById(R.id.cb_terms);
        Button btnSignUp = findViewById(R.id.btn_signup);
        TextView tvLoginLink = findViewById(R.id.tv_login_link);

        btnSignUp.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || etPass.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!cbTerms.isChecked()) {
                Toast.makeText(this, "Please agree to terms", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Account Created Successfully!", Toast.LENGTH_SHORT).show();
            finish(); // Return to Login Screen
        });

        tvLoginLink.setOnClickListener(v -> finish());
    }
}