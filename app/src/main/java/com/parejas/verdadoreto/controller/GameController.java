package com.parejas.verdadoreto.controller;

import com.parejas.verdadoreto.model.Card;
import com.parejas.verdadoreto.model.CardType;
import com.parejas.verdadoreto.model.GameSession;
import com.parejas.verdadoreto.model.IntensityLevel;
import com.parejas.verdadoreto.model.Player;
import com.parejas.verdadoreto.network.ApiCallback;
import com.parejas.verdadoreto.util.GameState;

import java.util.List;

/**
 * Orchestrates game flow: turn management, card requests,
 * state transitions, and escalation logic.
 * Pure Java — no Android framework imports.
 */
public class GameController {

    private GameSession session;
    private final CardController cardController;
    private final GameViewCallback viewCallback;
    private final SessionController sessionController;
    private Card currentCard;

    public GameController(GameViewCallback viewCallback,
                          CardController cardController,
                          SessionController sessionController) {
        this.viewCallback = viewCallback;
        this.cardController = cardController;
        this.sessionController = sessionController;
    }

    /**
     * Initializes a new game, loads all cards, then signals the view to begin.
     */
    public void startGame(String p1Name, String p2Name, IntensityLevel level, int roundsPerLevel) {
        Player p1 = new Player(p1Name);
        Player p2 = new Player(p2Name);
        session = new GameSession(p1, p2, level);
        session.setRoundsPerLevel(roundsPerLevel);
        cardController.setCurrentLevel(level);
        viewCallback.showLoading(true);

        cardController.loadAllCards(new ApiCallback<List<Card>>() {
            @Override
            public void onSuccess(List<Card> data) {
                viewCallback.showLoading(false);
                session.setCurrentState(GameState.CHOOSING);
                viewCallback.updateTurnIndicator(session.getCurrentPlayer());
                viewCallback.showRoundNumber(session.getCurrentRound());
                viewCallback.updateRejectionCounters(0, 0);
            }

            @Override
            public void onError(String errorMessage) {
                viewCallback.showLoading(false);
                viewCallback.showError(errorMessage);
            }
        });
    }

    /**
     * Called when a player picks Verdad or Reto.
     */
    public void onPlayerChooses(CardType type) {
        Card card = cardController.getNextCard(type);

        if (card == null) {
            card = attemptEscalationAndRetry(type);
        }
        if (card == null) {
            viewCallback.showError("No hay más cartas disponibles.");
            return;
        }

        currentCard = card;
        session.setCurrentState(GameState.SHOWING_CARD);
        viewCallback.displayCard(card);
    }

    /**
     * Player completed the dare / answered the truth.
     */
    public void onCardCompleted() {
        session.addPlayedCard(currentCard);
        session.nextTurn();
        checkAutoEscalation();
        session.setCurrentState(GameState.CHOOSING);
        notifyViewOfTurnChange();
    }

    /**
     * Player rejected the card — counts as a penalty.
     */
    public void onCardRejected() {
        session.getCurrentPlayer().incrementRejections();
        session.setCurrentState(GameState.CARD_REJECTED);
        viewCallback.updateRejectionCounters(
                session.getPlayerOne().getRejectionCount(),
                session.getPlayerTwo().getRejectionCount());

        session.nextTurn();
        checkAutoEscalation();
        session.setCurrentState(GameState.CHOOSING);
        notifyViewOfTurnChange();
    }

    /**
     * Ends the game and navigates to results.
     */
    public void endGame() {
        session.setCurrentState(GameState.GAME_OVER);
        String winner = sessionController.getWinnerName(session);
        viewCallback.navigateToResults(
                session.getPlayerOne().getRejectionCount(),
                session.getPlayerTwo().getRejectionCount(),
                session.getCurrentRound(),
                session.getPlayerOne().getName(),
                session.getPlayerTwo().getName());
    }

    public GameSession getSession() {
        return session;
    }

    /* ── Private helpers ────────────────────────────────────── */

    private Card attemptEscalationAndRetry(CardType type) {
        if (session.canEscalate()) {
            session.escalateLevel();
            IntensityLevel newLevel = session.getCurrentLevel();
            cardController.setCurrentLevel(newLevel);
            viewCallback.onIntensityEscalated(newLevel);
            return cardController.getNextCard(type);
        }

        cardController.resetUsedCards();
        cardController.setCurrentLevel(IntensityLevel.INOCENTE);
        session.setCurrentLevel(IntensityLevel.INOCENTE);
        viewCallback.onIntensityEscalated(IntensityLevel.INOCENTE);
        return cardController.getNextCard(type);
    }

    private void checkAutoEscalation() {
        int roundsPerLevel = session.getRoundsPerLevel();
        if (roundsPerLevel > 0) {
            int turnsPlayed = session.getCurrentRound() - 1; 
            if (turnsPlayed > 0 && turnsPlayed % (roundsPerLevel * 2) == 0) {
                if (session.canEscalate()) {
                    session.escalateLevel();
                    IntensityLevel newLevel = session.getCurrentLevel();
                    cardController.setCurrentLevel(newLevel);
                    viewCallback.onIntensityEscalated(newLevel);
                }
            }
        }
    }

    private void notifyViewOfTurnChange() {
        viewCallback.updateTurnIndicator(session.getCurrentPlayer());
        viewCallback.showRoundNumber(session.getCurrentRound());
        viewCallback.updateRejectionCounters(
                session.getPlayerOne().getRejectionCount(),
                session.getPlayerTwo().getRejectionCount());
    }
}
