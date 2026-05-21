package com.parejas.verdadoreto.controller;

import com.parejas.verdadoreto.model.Card;
import com.parejas.verdadoreto.model.IntensityLevel;
import com.parejas.verdadoreto.model.Player;

/**
 * Contract interface between the GameController and the View (GameActivity).
 *
 * <p>The GameActivity implements this interface so the controller can
 * drive UI updates without depending on Android framework classes.</p>
 *
 * @author Verdad o Reto para Parejas
 */
public interface GameViewCallback {

    /**
     * Displays the given card on screen with a flip animation.
     *
     * @param card the card to display
     */
    void displayCard(Card card);

    /**
     * Updates the turn indicator to reflect the current player.
     *
     * @param currentPlayer the player whose turn it is
     */
    void updateTurnIndicator(Player currentPlayer);

    /**
     * Updates the rejection counter badges for both players.
     *
     * @param p1Rejections player one's rejection count
     * @param p2Rejections player two's rejection count
     */
    void updateRejectionCounters(int p1Rejections, int p2Rejections);

    /**
     * Updates the round number display.
     *
     * @param round the current round number
     */
    void showRoundNumber(int round);

    /**
     * Called when the intensity level has been escalated.
     *
     * @param newLevel the new active intensity level
     */
    void onIntensityEscalated(IntensityLevel newLevel);

    /**
     * Navigates to the results screen with final game statistics.
     *
     * @param p1Rejections player one's total rejections
     * @param p2Rejections player two's total rejections
     * @param roundsPlayed total number of rounds played
     * @param p1Name       player one's name
     * @param p2Name       player two's name
     */
    void navigateToResults(int p1Rejections, int p2Rejections,
                           int roundsPlayed, String p1Name, String p2Name);

    /**
     * Shows or hides the loading indicator.
     *
     * @param isLoading {@code true} to show, {@code false} to hide
     */
    void showLoading(boolean isLoading);

    /**
     * Displays an error message to the user.
     *
     * @param message the error description
     */
    void showError(String message);
}
