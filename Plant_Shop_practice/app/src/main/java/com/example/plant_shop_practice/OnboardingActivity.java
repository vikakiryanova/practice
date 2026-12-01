package com.example.plant_shop_practice;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button btnNext;
    private TextView tvSkip;
    private LinearLayout dotsLayout;
    private View spacer;

    private final int[] images = {R.drawable.plant1, R.drawable.plant2, R.drawable.plant3};
    private final String[] titles = {"Best collection of\nindoor & outdoor plants", "Keep your\nplants alive", "Plant a tree &\ngreen the earth"};
    private final String[] descs = {
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fringilla in sed risus sit.",
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fringilla in sed risus sit.",
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fringilla in sed risus sit."
    };
    private final String highlightColor = "#5A8C4A";

    private View[] dots;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        btnNext = findViewById(R.id.btnNext);
        tvSkip = findViewById(R.id.tvSkip);
        dotsLayout = findViewById(R.id.dotsLayout);
        spacer = findViewById(R.id.spacer);

        viewPager.setAdapter(new OnboardingAdapter());

        setupDots();
        updateDots(0);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);

                updateDots(position);

                LinearLayout.LayoutParams btnParams = (LinearLayout.LayoutParams) btnNext.getLayoutParams();
                LinearLayout.LayoutParams spacerParams = (LinearLayout.LayoutParams) spacer.getLayoutParams();

                if (position == 2) {
                    tvSkip.setVisibility(View.GONE);
                    btnNext.setText("Get Started");

                    spacer.setVisibility(View.GONE);

                    btnParams.width = 0;
                    btnParams.weight = 1;
                    btnNext.setLayoutParams(btnParams);
                } else {
                    tvSkip.setVisibility(View.VISIBLE);
                    btnNext.setText("Next");

                    spacer.setVisibility(View.VISIBLE);

                    btnParams.width = (int) (120 * getResources().getDisplayMetrics().density);
                    btnParams.weight = 0;
                    btnNext.setLayoutParams(btnParams);
                }
            }
        });

        btnNext.setOnClickListener(v -> {
            if (viewPager.getCurrentItem() + 1 < images.length) {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            } else {
                startActivity(new Intent(OnboardingActivity.this, LoginActivity.class));
                finish();
            }
        });

        tvSkip.setOnClickListener(v -> {
            startActivity(new Intent(OnboardingActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void setupDots() {
        dots = new View[images.length];
        for (int i = 0; i < images.length; i++) {
            View dot = new View(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(20, 20);
            params.setMargins(8, 8, 8, 8);
            dot.setLayoutParams(params);
            dot.setBackgroundResource(R.drawable.dot_inactive);

            dotsLayout.addView(dot);
            dots[i] = dot;
        }
    }

    private void updateDots(int position) {
        for (int i = 0; i < dots.length; i++) {
            if (i == position) {
                dots[i].setBackgroundResource(R.drawable.dot_active);
            } else {
                dots[i].setBackgroundResource(R.drawable.dot_inactive);
            }
        }
    }

    private class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.ViewHolder> {

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_onboarding, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            holder.image.setImageResource(images[position]);
            holder.desc.setText(descs[position]);

            String fullText = titles[position];
            SpannableString spannable = new SpannableString(fullText);

            int startIndex = -1;
            int endIndex = -1;

            if (position == 0) {
                startIndex = fullText.indexOf("indoor");
                endIndex = fullText.length();
            } else if (position == 1) {
                startIndex = fullText.indexOf("alive");
                endIndex = startIndex + "alive".length();
            } else if (position == 2) {
                startIndex = fullText.indexOf("green");
                endIndex = fullText.length();
            }

            if (startIndex != -1 && endIndex != -1) {
                spannable.setSpan(new ForegroundColorSpan(Color.parseColor(highlightColor)),
                        startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            holder.title.setText(spannable);
        }

        @Override
        public int getItemCount() {
            return images.length;
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView image;
            TextView title, desc;

            ViewHolder(View itemView) {
                super(itemView);
                image = itemView.findViewById(R.id.ivOnboardingImage);
                title = itemView.findViewById(R.id.tvOnboardingTitle);
                desc = itemView.findViewById(R.id.tvOnboardingDesc);
            }
        }
    }
}