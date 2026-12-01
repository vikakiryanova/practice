package com.example.plant_shop_practice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class DetailActivity extends AppCompatActivity {

    private double basePrice = 0.0;
    private int currentQuantity = 0;

    private TextView tvQuantity, tvMinus, tvPlus, tvPrice, tvTitle, tvDesc, tvRatingText;
    private Button btnAddToCart;
    private ImageView ivImage, imgReturnBack;
    private RatingBar rbDetailRating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ivImage = findViewById(R.id.ivDetailImage);
        tvTitle = findViewById(R.id.tvDetailTitle);
        tvPrice = findViewById(R.id.tvDetailPrice);
        tvDesc = findViewById(R.id.tvDetailDesc);
        imgReturnBack = findViewById(R.id.imgReturnBack);
        rbDetailRating = findViewById(R.id.rbDetailRating);
        tvRatingText = findViewById(R.id.tvRatingText);

        tvQuantity = findViewById(R.id.tvQuantity);
        tvMinus = findViewById(R.id.tvMinus);
        tvPlus = findViewById(R.id.tvPlus);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        Intent intent = getIntent();
        if (intent != null) {
            String name = intent.getStringExtra("PLANT_NAME");
            String priceStr = intent.getStringExtra("PLANT_PRICE");
            String desc = intent.getStringExtra("PLANT_DESC");
            int imageResId = intent.getIntExtra("PLANT_IMAGE", 0);
            float rating = intent.getFloatExtra("PLANT_RATING", 0.0f);

            tvTitle.setText(name);
            tvPrice.setText(priceStr);
            tvDesc.setText(desc);
            rbDetailRating.setRating(rating);
            tvRatingText.setText(String.valueOf(rating));

            if (imageResId != 0) {
                ivImage.setImageResource(imageResId);
            }

            if (priceStr != null) {
                try {
                    String cleanPrice = priceStr.replaceAll("[^0-9.]", "");
                    basePrice = Double.parseDouble(cleanPrice);
                } catch (Exception e) {
                    basePrice = 0.0;
                }
            }
        }

        updateUI();

        tvPlus.setOnClickListener(v -> {
            currentQuantity++;
            updateUI();
        });

        tvMinus.setOnClickListener(v -> {
            if (currentQuantity > 0) {
                currentQuantity--;
                updateUI();
            }
        });

        btnAddToCart.setOnClickListener(v -> {
            if (currentQuantity == 0) {
                currentQuantity = 1;
                updateUI();
            }

            String name = intent.getStringExtra("PLANT_NAME");
            String price = intent.getStringExtra("PLANT_PRICE");
            String desc = intent.getStringExtra("PLANT_DESC");
            int imageResId = intent.getIntExtra("PLANT_IMAGE", 0);
            float rating = intent.getFloatExtra("PLANT_RATING", 0.0f);

            Plant newCartPlant = new Plant(name, "", desc, price, imageResId, rating);
            newCartPlant.setQuantity(currentQuantity);

            CartManager.addToCart(newCartPlant);

        });

        imgReturnBack.setOnClickListener(v -> {
            startActivity(new Intent(DetailActivity.this, MainActivity.class));
            finish();
        });
    }

    private void updateUI() {
        tvQuantity.setText(String.valueOf(currentQuantity));
        double totalPrice = currentQuantity * basePrice;
        String buttonText = "Add to Cart   |   $" + String.format(java.util.Locale.US, "%.2f", totalPrice);
        btnAddToCart.setText(buttonText);
    }
}