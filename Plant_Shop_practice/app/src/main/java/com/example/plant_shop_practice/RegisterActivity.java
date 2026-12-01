package com.example.plant_shop_practice;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {
    private TextInputEditText etFirstName, etLastName, etEmailAddress, etPassword, etConfirmPassword;
    private TextInputLayout tilFirstName, tilLastName, tilEmailAddress, tilPassword, tilConfirmPassword;
    private CheckBox checkBox;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvAgreeGreen = findViewById(R.id.tvAgreeGreen);

        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmailAddress = findViewById(R.id.etEmailAddress);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        checkBox = findViewById(R.id.cbAgree);

        tilFirstName = findViewById(R.id.tilFirstName);
        tilLastName = findViewById(R.id.tilLastName);
        tilEmailAddress = findViewById(R.id.tilEmailAddress);
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword);

        TextView tvGoToRegister = findViewById(R.id.tvGoToLogin);
        tvGoToRegister.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });

        String fullText = "I agree to the Terms & Conditions & Privacy Policy set out by this site.";
        SpannableString spannable = new SpannableString(fullText);

        int startIndex = fullText.indexOf("Terms");
        int endIndex = fullText.indexOf(" set out");

        if (startIndex != -1 && endIndex != -1) {
            spannable.setSpan(new ForegroundColorSpan(Color.parseColor("#5A8C4A")),
                    startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }

        tvAgreeGreen.setText(spannable);

        btnRegister.setOnClickListener(v -> {
            if (checkEditText()) {
                String email = etEmailAddress.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String firstName = etFirstName.getText().toString().trim();

                android.content.SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                android.content.SharedPreferences.Editor editor = prefs.edit();

                editor.putString("saved_email", email);
                editor.putString("saved_password", password);
                editor.putString("saved_name", firstName);
                editor.apply();

                Toast.makeText(this, "Регистрация успешна!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                finish();
            }
        });

    }
    private boolean checkEditText() {
        boolean isRight = true;

        tilFirstName.setError(null);
        tilLastName.setError(null);
        tilEmailAddress.setError(null);
        tilPassword.setError(null);
        tilConfirmPassword.setError(null);

        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String email = etEmailAddress.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(firstName)) {
            tilFirstName.setError("Enter your name");
            isRight = false;
        }

        if (TextUtils.isEmpty(lastName)) {
            tilLastName.setError("Enter your last name");
            isRight = false;
        }

        if (TextUtils.isEmpty(email)) {
            tilEmailAddress.setError("Enter your Email");
            isRight = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmailAddress.setError("Invalid email format");
            isRight = false;
        }

        if (TextUtils.isEmpty(password)) {
            tilPassword.setError("Enter password");
            isRight = false;
        } else if (password.length() != 8
                || !password.matches(".*[0-9].*")
                || !password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?~].*")
                || password.matches(".*[a-zA-Zа-яА-Я].*")) {

            tilPassword.setError("The password must be exactly 8 characters long, contain only numbers and special characters, and include at least 1 character of each type.");
            isRight = false;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            tilConfirmPassword.setError("Confirm password");
            isRight = false;
        } else if (!password.equals(confirmPassword)) {
            tilConfirmPassword.setError("Passwords do not match");
            isRight = false;
        }

        if (!checkBox.isChecked()) {
            Toast.makeText(this, "You must agree to the terms", Toast.LENGTH_SHORT).show();
            isRight = false;
        }

        return isRight;
    }
}
