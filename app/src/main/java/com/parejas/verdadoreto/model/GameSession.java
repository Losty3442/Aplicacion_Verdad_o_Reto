package com.parejas.verdadoreto.model;

import com.parejas.verdadoreto.util.GameState;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an active game session between two players.
 *
 * <p>Manages turn rotation, round tracking, intensity escalation,
 * and the list of already-played cards to prevent repeats.</p>
 *
 * @author Verdad o Reto para Parejas
 */
public class GameSession {

    private Player playerOne;
    private Player playerTwo;
    private int currentRound;
    private IntensityLevel currentLevel;
    private List<Card> playedCards;
    private GameState currentState;
    private int roundsPerLevel;

    /**
     * Creates a new game session.
     *
     * @param playerOne     the first player
     * @param playerTwo     the second player
     * @param startingLevel the initial intensity level
     */
    public GameSession(Player playerOne, Player playerTwo,
                       IntensityLevel startingLevel) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.currentRound = 1;
        this.currentLevel = startingLevel;
        this.playedCards = new ArrayList<>();
        this.currentState = GameState.SETUP;

        this.playerOne.setCurrentTurn(true);
    }

    /**
     * Returns whichever player's turn flag is currently active.
     *
     * @return the current player
     */
    public Player getCurrentPlayer() {
        if (playerOne.isCurrentTurn()) {
            return playerOne;
        }
        return playerTwo;
    }

    /**
     * Toggles the turn between the two players and increments
     * the round counter.
     */
    public void nextTurn() {
        boolean wasPlayerOne = playerOne.isCurrentTurn();
        playerOne.setCurrentTurn(!wasPlayerOne);
        playerTwo.setCurrentTurn(wasPlayerOne);
        currentRound++;
    }

    /**
     * Records a card as played to avoid showing it again.
     *
     * @param card the card that was just played
     */
    public void addPlayedCard(Card card) {
        playedCards.add(card);
    }

    /**
     * Escalates the intensity level to the next tier, if available.
     * Does nothing if already at the maximum level.
     */
    public void escalateLevel() {
        IntensityLevel next = currentLevel.getNextLevel();
        if (next != null) {
            currentLevel = next;
        }
    }

    /**
     * Checks whether the intensity can still be escalated.
     *
     * @return {@code true} if a higher level exists
     */
    public boolean canEscalate() {
        return currentLevel.getNextLevel() != null;
    }

    // ── Getters & Setters ──

    public Player getPlayerOne() {
        return playerOne;
    }

    public void setPlayerOne(Player playerOne) {
        this.playerOne = playerOne;
    }

    public Player getPlayerTwo() {
        return playerTwo;
    }

    public void setPlayerTwo(Player playerTwo) {
        this.playerTwo = playerTwo;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public void setCurrentRound(int currentRound) {
        this.currentRound = currentRound;
    }

    public IntensityLevel getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(IntensityLevel currentLevel) {
        this.currentLevel = currentLevel;
    }

    public List<Card> getPlayedCards() {
        return playedCards;
    }

    public void setPlayedCards(List<Card> playedCards) {
        this.playedCards = playedCards;
    }

    public GameState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(GameState currentState) {
        this.currentState = currentState;
    }

    public int getRoundsPerLevel() {
        return roundsPerLevel;
    }

    public void setRoundsPerLevel(int roundsPerLevel) {
        this.roundsPerLevel = roundsPerLevel;
    }
}
