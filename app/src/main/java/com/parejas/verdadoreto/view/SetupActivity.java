package com.parejas.verdadoreto.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import com.google.android.material.card.MaterialCardView;

import com.google.android.material.snackbar.Snackbar;
import com.parejas.verdadoreto.R;
import com.parejas.verdadoreto.databinding.ActivitySetupBinding;
import com.parejas.verdadoreto.model.IntensityLevel;
import com.parejas.verdadoreto.util.Constants;

/**
 * Setup screen — collects player names and intensity level before
 * starting the game. Validation is simple enough to live in the View.
 */
public class SetupActivity extends AppCompatActivity {

    private ActivitySetupBinding binding;
    private IntensityLevel selectedLevel;
    private MaterialCardView selectedCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySetupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupLevelCardListeners();
        setupPlayButton();
    }

    /* ── Level selection ────────────────────────────────────── */

    private void setupLevelCardListeners() {
        binding.cardInocente.setOnClickListener(v ->
                selectLevel(binding.cardInocente, IntensityLevel.INOCENTE));
        binding.cardCoqueto.setOnClickListener(v ->
                selectLevel(binding.cardCoqueto, IntensityLevel.COQUETO));
        binding.cardAtrevido.setOnClickListener(v ->
                selectLevel(binding.cardAtrevido, IntensityLevel.ATREVIDO));
        binding.cardSinLimites.setOnClickListener(v ->
                selectLevel(binding.cardSinLimites, IntensityLevel.SIN_LIMITES));
    }

    private void selectLevel(MaterialCardView card, IntensityLevel level) {
        if (selectedCard != null) {
            selectedCard.setCardElevation(2f);
            selectedCard.setAlpha(0.7f);
            selectedCard.setStrokeColor(Color.TRANSPARENT);
            selectedCard.setStrokeWidth(0);
        }
        selectedCard = card;
        selectedLevel = level;
        card.setCardElevation(12f);
        card.setAlpha(1.0f);
        card.setStrokeColor(Color.WHITE);
        card.setStrokeWidth(6);
    }

    /* ── Play button / validation ───────────────────────────── */

    private void setupPlayButton() {
        startPulseAnimation(binding.btnPlay);
        binding.btnPlay.setOnClickListener(v -> {
            if (!isInputValid()) return;
            launchGameActivity();
        });
    }

    private void startPulseAnimation(android.view.View view) {
        android.animation.ObjectAnimator scaleDownX = android.animation.ObjectAnimator.ofFloat(view, "scaleX", 0.95f);
        android.animation.ObjectAnimator scaleDownY = android.animation.ObjectAnimator.ofFloat(view, "scaleY", 0.95f);
        scaleDownX.setDuration(800);
        scaleDownY.setDuration(800);
        scaleDownX.setRepeatCount(android.animation.ValueAnimator.INFINITE);
        scaleDownX.setRepeatMode(android.animation.ValueAnimator.REVERSE);
        scaleDownY.setRepeatCount(android.animation.ValueAnimator.INFINITE);
        scaleDownY.setRepeatMode(android.animation.ValueAnimator.REVERSE);

        android.animation.AnimatorSet scaleDown = new android.animation.AnimatorSet();
        scaleDown.play(scaleDownX).with(scaleDownY);
        scaleDown.start();
    }

    private boolean isInputValid() {
        String p1 = getPlayerOneName();
        String p2 = getPlayerTwoName();

        if (p1.isEmpty() || p2.isEmpty()) {
            showSnackbar(getString(R.string.error_empty_names));
            return false;
        }
        if (p1.length() < Constants.MIN_NAME_LENGTH
                || p2.length() < Constants.MIN_NAME_LENGTH) {
            showSnackbar(getString(R.string.error_name_too_short));
            return false;
        }
        if (p1.length() > Constants.MAX_NAME_LENGTH
                || p2.length() > Constants.MAX_NAME_LENGTH) {
            showSnackbar(getString(R.string.error_name_too_long));
            return false;
        }
        if (selectedLevel == null) {
            showSnackbar(getString(R.string.error_no_level_selected));
            return false;
        }
        return true;
    }

    private void launchGameActivity() {
        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra(Constants.INTENT_KEY_PLAYER_ONE_NAME, getPlayerOneName());
        intent.putExtra(Constants.INTENT_KEY_PLAYER_TWO_NAME, getPlayerTwoName());
        intent.putExtra(Constants.INTENT_KEY_INTENSITY_LEVEL, selectedLevel.getApiValue());
        
        int roundsPerLevel = (int) binding.sliderRounds.getValue();
        intent.putExtra(Constants.INTENT_KEY_ROUNDS_PER_LEVEL, roundsPerLevel);
        
        startActivity(intent);
        finish();
    }

    /* ── Helpers ─────────────────────────────────────────────── */

    private String getPlayerOneName() {
        return binding.etPlayerOneName.getText().toString().trim();
    }

    private String getPlayerTwoName() {
        return binding.etPlayerTwoName.getText().toString().trim();
    }

    private void showSnackbar(String message) {
        Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_SHORT).show();
    }
}
