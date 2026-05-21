package com.parejas.verdadoreto.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.parejas.verdadoreto.R;
import com.parejas.verdadoreto.databinding.ActivityMainBinding;

/**
 * Launcher screen — displays the app title and a "Start" button.
 * Contains zero business logic; purely a navigation entry point.
 */
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupClickListeners();
        playEntranceAnimation();
    }

    private void playEntranceAnimation() {
        binding.ivHeroIcon.setAlpha(0f);
        binding.ivHeroIcon.setTranslationY(50f);
        binding.tvTitle.setAlpha(0f);
        binding.tvTitle.setTranslationY(50f);
        binding.btnStartGame.setAlpha(0f);
        binding.btnStartGame.setTranslationY(50f);
        binding.tvFooter.setAlpha(0f);

        binding.ivHeroIcon.animate().alpha(1f).translationY(0f).setDuration(800).setStartDelay(100).start();
        binding.tvTitle.animate().alpha(1f).translationY(0f).setDuration(800).setStartDelay(300).start();
        binding.btnStartGame.animate().alpha(1f).translationY(0f).setDuration(800).setStartDelay(500).start();
        binding.tvFooter.animate().alpha(1f).setDuration(800).setStartDelay(700).start();
    }

    private void setupClickListeners() {
        binding.btnStartGame.setOnClickListener(v -> {
            Intent intent = new Intent(this, SetupActivity.class);
            startActivity(intent);
        });
    }
}
