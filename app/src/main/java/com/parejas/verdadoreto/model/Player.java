package com.parejas.verdadoreto.model;

/**
 * Represents a player in the game session.
 *
 * <p>Each player has a name, a rejection counter that tracks how many
 * cards they have rejected, and a turn flag indicating whether it is
 * currently their turn to play.</p>
 *
 * @author Verdad o Reto para Parejas
 */
public class Player {

    private String name;
    private int rejectionCount;
    private boolean isCurrentTurn;

    /**
     * Creates a new player with the given name.
     * Rejection count starts at 0 and turn flag defaults to false.
     *
     * @param name the player's display name
     */
    public Player(String name) {
        this.name = name;
        this.rejectionCount = 0;
        this.isCurrentTurn = false;
    }

    /**
     * Increments the player's rejection count by one.
     */
    public void incrementRejections() {
        this.rejectionCount++;
    }

    /**
     * Returns the player's display name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the player's display name.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the number of cards this player has rejected.
     *
     * @return the rejection count
     */
    public int getRejectionCount() {
        return rejectionCount;
    }

    /**
     * Sets the rejection count to a specific value.
     *
     * @param rejectionCount the new rejection count
     */
    public void setRejectionCount(int rejectionCount) {
        this.rejectionCount = rejectionCount;
    }

    /**
     * Returns whether it is currently this player's turn.
     *
     * @return {@code true} if it is this player's turn
     */
    public boolean isCurrentTurn() {
        return isCurrentTurn;
    }

    /**
     * Sets whether it is currently this player's turn.
     *
     * @param currentTurn {@code true} to mark this player's turn
     */
    public void setCurrentTurn(boolean currentTurn) {
        this.isCurrentTurn = currentTurn;
    }
}
