package com.parejas.verdadoreto.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.parejas.verdadoreto.R;
import com.parejas.verdadoreto.databinding.ActivityResultsBinding;
import com.parejas.verdadoreto.util.Constants;

/**
 * Displays the end-of-game summary: per-player rejection counts,
 * rounds played, and the winner (or a tie announcement).
 */
public class ResultsActivity extends AppCompatActivity {

    private ActivityResultsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityResultsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        displayResults();
        setupButtons();
    }

    /* ── Display ────────────────────────────────────────────── */

    private void displayResults() {
        String p1Name = getIntent().getStringExtra(Constants.INTENT_KEY_P1_NAME);
        String p2Name = getIntent().getStringExtra(Constants.INTENT_KEY_P2_NAME);
        int p1Rej = getIntent().getIntExtra(Constants.INTENT_KEY_P1_REJECTIONS, 0);
        int p2Rej = getIntent().getIntExtra(Constants.INTENT_KEY_P2_REJECTIONS, 0);
        int rounds = getIntent().getIntExtra(Constants.INTENT_KEY_ROUNDS_PLAYED, 0);

        binding.tvP1ResultName.setText(p1Name);
        binding.tvP2ResultName.setText(p2Name);
        binding.tvP1ResultRejections.setText(String.valueOf(p1Rej));
        binding.tvP2ResultRejections.setText(String.valueOf(p2Rej));
        binding.tvRoundsPlayed.setText(getString(R.string.rounds_played, rounds));

        announceWinner(p1Name, p2Name, p1Rej, p2Rej);
    }

    private void announceWinner(String p1, String p2, int p1Rej, int p2Rej) {
        if (p1Rej == p2Rej) {
            binding.tvWinnerAnnouncement.setText(getString(R.string.result_tie));
            binding.tvTrophy.setText(getString(R.string.trophy_tie));
            return;
        }

        String winner = (p1Rej < p2Rej) ? p1 : p2;
        binding.tvWinnerAnnouncement.setText(getString(R.string.result_winner, winner));
        binding.tvTrophy.setText(getString(R.string.trophy_winner));
        highlightWinnerCard(p1Rej < p2Rej);
    }

    private void highlightWinnerCard(boolean isPlayerOne) {
        if (isPlayerOne) {
            binding.cardP1Results.setCardElevation(16f);
            binding.cardP2Results.setAlpha(0.6f);
        } else {
            binding.cardP2Results.setCardElevation(16f);
            binding.cardP1Results.setAlpha(0.6f);
        }
    }

    /* ── Navigation ─────────────────────────────────────────── */

    private void setupButtons() {
        binding.btnPlayAgain.setOnClickListener(v -> {
            startActivity(new Intent(this, SetupActivity.class));
            finish();
        });

        binding.btnBackToMenu.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
