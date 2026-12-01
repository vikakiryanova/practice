package com.example.plant_shop_practice;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvCategories, rvMyFavourite;
    private TextView tvCategoryName, tvGreeting;
    private PlantAdapter verticalAdapter;
    private List<Plant> allPlants = new ArrayList<>();
    private List<Plant> filteredPlants = new ArrayList<>();
    private ImageView ivProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvGreeting = findViewById(R.id.tvGreeting);
        rvCategories = findViewById(R.id.rvMostPopular);
        rvMyFavourite = findViewById(R.id.rvMyFavourite);
        tvCategoryName = findViewById(R.id.tvCategoryName);
        ivProfile = findViewById(R.id.ivProfile);

        for (int i = 0; i < 100; i++) {
            allPlants.add(new Plant("Rose", "Outdoor Plant", "A classic symbol of love and beauty. This rose features vibrant petals and a delicate fragrance that will fill your room.", "$100.00", R.drawable.plant_leon, 5.0f));
            allPlants.add(new Plant("Peperomia Flex", "Indoor Plant", "A stylish indoor plant with rippled, glossy leaves. It is easy to care for, compact, and perfect for desks or shelves.", "$60.00", R.drawable.plant1, 4.8f));
            allPlants.add(new Plant("Pepper Face", "Indoor Plant", "A unique plant with beautiful heart-shaped leaves and a speckled pattern. It brings a fresh, exotic vibe to any space.", "$55.00", R.drawable.plant2, 4.6f));
            allPlants.add(new Plant("Calathea", "Outdoor Plant", "Known for its striking striped leaves and dynamic movement. This plant adds a touch of tropical elegance to your home decor.", "$75.00", R.drawable.plant3, 4.7f));
            allPlants.add(new Plant("Red Ixora Tree", "Flowering", "A beautiful bonsai-style tree with vibrant red clusters of flowers. It brings a bold, tropical energy and requires bright light to thrive.", "$145.00", R.drawable.plant_red_tree, 4.9f));
            allPlants.add(new Plant("Pink Azalea", "Flowering", "Known for its stunning pink blooms, this bonsai tree is a true showstopper. Its delicate petals and lush green leaves create a romantic atmosphere.", "$110.00", R.drawable.plant_pink_azalea, 4.8f));
        }

        filteredPlants.addAll(allPlants);

        verticalAdapter = new PlantAdapter(this, filteredPlants, true);
        rvMyFavourite.setAdapter(verticalAdapter);

        setupCategories();
        filterVerticalList("All");

        ivProfile.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProfileActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfileAvatar();

        String userName = getSharedPreferences("UserProfile", MODE_PRIVATE).getString("user_name", "User");
        tvGreeting.setText("Good Morning, " + userName + " 👋");
    }

    private void loadProfileAvatar() {
        if (ivProfile != null) {
            String avatarUri = getSharedPreferences("UserProfile", MODE_PRIVATE).getString("avatar_uri", "");

            if (!avatarUri.isEmpty()) {
                if (avatarUri.startsWith("content://")) {
                    ivProfile.setImageResource(R.drawable.personal_account);
                } else {
                    try {
                        ivProfile.setImageURI(Uri.parse(avatarUri));
                        ivProfile.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    } catch (Exception e) {
                        ivProfile.setImageResource(R.drawable.personal_account);
                    }
                }
            } else {
                ivProfile.setImageResource(R.drawable.personal_account);
            }
        }
    }

    private void setupCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("All"));
        categories.add(new Category("Indoor Plant"));
        categories.add(new Category("Outdoor Plant"));
        categories.add(new Category("Flowering"));

        CategoryAdapter categoryAdapter = new CategoryAdapter(this, categories, categoryName -> {
            filterVerticalList(categoryName);
        });

        rvCategories.setAdapter(categoryAdapter);
    }

    private void filterVerticalList(String categoryName) {
        filteredPlants.clear();

        if (categoryName.equals("All")) {
            tvCategoryName.setText("All Plants");
            filteredPlants.addAll(allPlants);
        } else {
            tvCategoryName.setText(categoryName);
            for (Plant plant : allPlants) {
                if (plant.getType().equalsIgnoreCase(categoryName)) {
                    filteredPlants.add(plant);
                }
            }
        }

        verticalAdapter.notifyDataSetChanged();
    }
}