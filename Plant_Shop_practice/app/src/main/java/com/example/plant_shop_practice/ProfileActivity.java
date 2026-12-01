package com.example.plant_shop_practice;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageView ivAvatar;
    private EditText etFirstName;
    private SharedPreferences profilePrefs;

    private void saveImageToInternalStorage(Uri uri) {
        try {
            java.io.InputStream inputStream = getContentResolver().openInputStream(uri);
            java.io.File file = new java.io.File(getFilesDir(), "profile_avatar.jpg");
            java.io.OutputStream outputStream = new java.io.FileOutputStream(file);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.close();
            inputStream.close();

            profilePrefs.edit().putString("avatar_uri", Uri.fromFile(file).toString()).apply();
            ivAvatar.setImageURI(Uri.fromFile(file));

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Ошибка загрузки фото", Toast.LENGTH_SHORT).show();
        }
    }

    private final ActivityResultLauncher<String> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    saveImageToInternalStorage(uri);
                }
            }
    );

    private final ActivityResultLauncher<String> filesLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    if (getContentResolver().getType(uri).startsWith("image/")) {
                        saveImageToInternalStorage(uri);
                    } else {
                        Toast.makeText(this, "Пожалуйста, выберите изображение", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ImageView ivBack = findViewById(R.id.ivBack);
        ivAvatar = findViewById(R.id.ivProfileAvatar);
        etFirstName = findViewById(R.id.etProfileFirstName);

        Button btnChangeAvatar = findViewById(R.id.btnChangeAvatar);
        Button btnSave = findViewById(R.id.btnSaveChanges);
        Button btnLogout = findViewById(R.id.btnLogout);
        Button btnExit = findViewById(R.id.btnExitApp);

        profilePrefs = getSharedPreferences("UserProfile", MODE_PRIVATE);

        loadProfileData();

        ivBack.setOnClickListener(v -> finish());

        btnChangeAvatar.setOnClickListener(v -> {
            String[] options = {"Галерея", "Файлы (Проводник)"};
            new AlertDialog.Builder(this)
                    .setTitle("Откуда взять фото?")
                    .setItems(options, (dialog, which) -> {
                        if (which == 0) {
                            galleryLauncher.launch("image/*");
                        } else {
                            filesLauncher.launch("*/*");
                        }
                    })
                    .show();
        });

        btnSave.setOnClickListener(v -> {
            String newFirstName = etFirstName.getText().toString().trim();

            if (newFirstName.isEmpty()) {
                Toast.makeText(this, "Введите имя", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Подтверждение")
                    .setMessage("Вы уверены, что хотите изменить данные?")
                    .setPositiveButton("Да", (dialog, which) -> {
                        profilePrefs.edit().putString("user_name", newFirstName).apply();

                        getSharedPreferences("UserPrefs", MODE_PRIVATE).edit().putString("saved_name", newFirstName).apply();

                        Toast.makeText(this, "Данные сохранены!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Отмена", (dialog, which) -> dialog.dismiss())
                    .show();
        });

        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Выход из аккаунта")
                    .setMessage("Вы уверены? Все ваши данные будут удалены с этого устройства.")
                    .setPositiveButton("Выйти", (dialog, which) -> {
                        java.io.File file = new java.io.File(getFilesDir(), "profile_avatar.jpg");
                        if (file.exists()) {
                            file.delete();
                        }

                        profilePrefs.edit().clear().apply();
                        getSharedPreferences("UserPrefs", MODE_PRIVATE).edit().clear().apply();

                        Toast.makeText(this, "Вы вышли из аккаунта", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(ProfileActivity.this, LoginActivity.class));
                        finish();
                    })
                    .setNegativeButton("Отмена", (dialog, which) -> dialog.dismiss())
                    .show();
        });

        btnExit.setOnClickListener(v -> {
            finishAffinity();
        });
    }

    private void loadProfileData() {
        String name = profilePrefs.getString("user_name", "");
        String avatarUri = profilePrefs.getString("avatar_uri", "");

        etFirstName.setText(name);

        if (!avatarUri.isEmpty()) {
            ivAvatar.setImageURI(Uri.parse(avatarUri));
        }
    }
}