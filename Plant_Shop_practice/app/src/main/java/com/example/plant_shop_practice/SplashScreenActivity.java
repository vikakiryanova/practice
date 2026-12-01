package com.example.plant_shop_practice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashScreenActivity extends AppCompatActivity implements LoadingTask.LoadingTaskFinishedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        ProgressBar progressBar = findViewById(R.id.progressBar);
        TextView tvProgress = findViewById(R.id.tvProgress);
        new LoadingTask(progressBar, tvProgress, this).execute("http://developer.alexanderklimov.ru/android");
    }

    @Override
    public void onTaskFinished() {
        completeSplash();
    }

    private void completeSplash() {
        Intent intent = new Intent(SplashScreenActivity.this, OnboardingActivity.class);
        startActivity(intent);
        finish();
    }
}