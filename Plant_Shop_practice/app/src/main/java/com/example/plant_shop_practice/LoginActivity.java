package com.example.plant_shop_practice;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {
    private TextView tvGoToRegister;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tvGoToRegister = findViewById(R.id.tvGoToRegister);
        tvGoToRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            finish();
        });

        Button btnLogin = findViewById(R.id.btnLogin);
        TextInputEditText etLoginEmail = findViewById(R.id.etEmail);
        TextInputEditText etLoginPassword = findViewById(R.id.etPassword);

        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        String savedEmailForAutoFill = prefs.getString("saved_email", "");

        if (!savedEmailForAutoFill.isEmpty()) {
            etLoginEmail.setText(savedEmailForAutoFill);
            etLoginPassword.requestFocus();
        }

        btnLogin.setOnClickListener(v -> {
            String enteredEmail = etLoginEmail.getText().toString().trim();
            String enteredPassword = etLoginPassword.getText().toString().trim();

            String savedEmail = prefs.getString("saved_email", "");
            String savedPassword = prefs.getString("saved_password", "");

            if (enteredEmail.equals(savedEmail) && enteredPassword.equals(savedPassword)) {
                Toast.makeText(this, "Вход выполнен успешно!", Toast.LENGTH_SHORT).show();

                prefs.edit().putString("saved_email", enteredEmail).apply();

                String savedName = prefs.getString("saved_name", "User");
                getSharedPreferences("UserProfile", MODE_PRIVATE).edit().putString("user_name", savedName).apply();

                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Неверный Email или пароль", Toast.LENGTH_SHORT).show();
            }
        });
    }
}