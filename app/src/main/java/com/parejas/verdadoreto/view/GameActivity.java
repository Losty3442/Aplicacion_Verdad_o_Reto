package com.parejas.verdadoreto.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.snackbar.Snackbar;
import com.parejas.verdadoreto.R;
import com.parejas.verdadoreto.controller.CardController;
import com.parejas.verdadoreto.controller.GameController;
import com.parejas.verdadoreto.controller.GameViewCallback;
import com.parejas.verdadoreto.controller.SessionController;
import com.parejas.verdadoreto.databinding.ActivityGameBinding;
import com.parejas.verdadoreto.model.Card;
import com.parejas.verdadoreto.model.CardType;
import com.parejas.verdadoreto.model.IntensityLevel;
import com.parejas.verdadoreto.model.Player;
import com.parejas.verdadoreto.network.CardRepository;
import com.parejas.verdadoreto.network.SupabaseClient;
import com.parejas.verdadoreto.util.Constants;

/**
 * Main gameplay screen. Implements {@link GameViewCallback} so the
 * controller can drive all UI updates without touching Android views.
 * Contains ZERO business logic — every user action delegates to
 * {@link GameController}.
 */
public class GameActivity extends AppCompatActivity implements GameViewCallback {

    private ActivityGameBinding binding;
    private GameController gameController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGameBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initializeControllers();
        setupListeners();
        showChooseLayout();
    }

    /* ── Initialization ─────────────────────────────────────── */

    private void initializeControllers() {
        try {
            String p1Name = getIntent().getStringExtra(Constants.INTENT_KEY_PLAYER_ONE_NAME);
            String p2Name = getIntent().getStringExtra(Constants.INTENT_KEY_PLAYER_TWO_NAME);
            int levelApi = getIntent().getIntExtra(Constants.INTENT_KEY_INTENSITY_LEVEL, 1);
            int roundsPerLevel = getIntent().getIntExtra(Constants.INTENT_KEY_ROUNDS_PER_LEVEL, 0);
            IntensityLevel level = IntensityLevel.fromApiValue(levelApi);

            CardRepository repository = new CardRepository(
                    SupabaseClient.getInstance().getCardApiService());
            CardController cardController = new CardController(repository);
            SessionController sessionController = new SessionController();
            gameController = new GameController(this, cardController, sessionController);
            gameController.startGame(p1Name, p2Name, level, roundsPerLevel);
        } catch (Exception e) {
            showError("Error crítico: " + e.getMessage());
        }
    }

    private void setupListeners() {
        binding.layoutChooseTypeFullScreen.setOnTouchListener((v, event) -> {
            if (event.getAction() == android.view.MotionEvent.ACTION_UP) {
                float x = event.getX();
                float y = event.getY();
                float width = v.getWidth();
                float height = v.getHeight();
                
                float lineY = height - (height / width) * x;
                if (y < lineY) {
                    gameController.onPlayerChooses(CardType.VERDAD);
                } else {
                    gameController.onPlayerChooses(CardType.RETO);
                }
            }
            return true;
        });
        binding.btnCompleted.setOnClickListener(v -> {
            gameController.onCardCompleted();
            showChooseLayout();
        });
        binding.btnReject.setOnClickListener(v -> {
            gameController.onCardRejected();
            showChooseLayout();
        });
        binding.btnEndGame.setOnClickListener(v -> gameController.endGame());
    }

    /* ── Layout toggling ────────────────────────────────────── */

    private void showChooseLayout() {
        binding.layoutResolveCard.setVisibility(View.GONE);
        binding.layoutChooseTypeFullScreen.setVisibility(View.VISIBLE);
        binding.layoutChooseTypeFullScreen.setAlpha(0f);
        binding.layoutChooseTypeFullScreen.animate()
                .alpha(1f)
                .setDuration(300)
                .start();
        
        binding.tvCardText.setText("¿Verdad o Reto?");
        binding.tvCardType.setText("");
        binding.cardViewMain.setCardBackgroundColor(ContextCompat.getColor(this, R.color.color_surface));
    }

    private void showResolveLayout() {
        binding.layoutChooseTypeFullScreen.setVisibility(View.GONE);
        binding.layoutResolveCard.setVisibility(View.VISIBLE);
        binding.layoutResolveCard.setAlpha(0f);
        binding.layoutResolveCard.setTranslationY(50f);
        binding.layoutResolveCard.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(300)
                .start();
    }

    /* ── GameViewCallback implementation ────────────────────── */

    @Override
    public void displayCard(Card card) {
        binding.cardViewMain.animate()
                .rotationY(90f)
                .setDuration(200)
                .withEndAction(() -> {
                    binding.tvCardText.setText(card.getText());
                    binding.tvCardType.setText(card.getCardType().getDisplayName());
                    
                    int bgColor = card.getCardType() == CardType.VERDAD ? 
                            R.color.color_truth_card : R.color.color_dare_card;
                    binding.cardViewMain.setCardBackgroundColor(ContextCompat.getColor(this, bgColor));
                    
                    binding.cardViewMain.setRotationY(-90f);
                    binding.cardViewMain.animate()
                            .rotationY(0f)
                            .setDuration(200)
                            .start();
                    showResolveLayout();
                })
                .start();
    }

    @Override
    public void updateTurnIndicator(Player player) {
        binding.tvCurrentPlayerName.setText(player.getName());
        binding.tvDiagonalPlayerName.setText(player.getName().toUpperCase());
    }

    @Override
    public void updateRejectionCounters(int p1Rejections, int p2Rejections) {
        binding.tvP1Rejections.setText(String.valueOf(p1Rejections));
        binding.tvP2Rejections.setText(String.valueOf(p2Rejections));
    }

    @Override
    public void showRoundNumber(int round) {
        binding.tvRoundNumber.setText(getString(R.string.round_number, round));
    }

    @Override
    public void onIntensityEscalated(IntensityLevel level) {
        binding.tvIntensityBadge.setText(level.getEmoji() + " " + level.getDisplayName());
        Snackbar.make(binding.getRoot(),
                getString(R.string.intensity_escalated, level.getDisplayName()),
                Snackbar.LENGTH_SHORT).show();
    }

    @Override
    public void navigateToResults(int p1Rej, int p2Rej, int rounds,
                                  String p1Name, String p2Name) {
        Intent intent = new Intent(this, ResultsActivity.class);
        intent.putExtra(Constants.INTENT_KEY_P1_REJECTIONS, p1Rej);
        intent.putExtra(Constants.INTENT_KEY_P2_REJECTIONS, p2Rej);
        intent.putExtra(Constants.INTENT_KEY_ROUNDS_PLAYED, rounds);
        intent.putExtra(Constants.INTENT_KEY_P1_NAME, p1Name);
        intent.putExtra(Constants.INTENT_KEY_P2_NAME, p2Name);
        startActivity(intent);
        finish();
    }

    @Override
    public void showLoading(boolean isLoading) {
        binding.progressBarLoading.setVisibility(
                isLoading ? View.VISIBLE : View.GONE);
    }

    @Override
    public void showError(String message) {
        Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_LONG).show();
    }
}
