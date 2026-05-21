package com.parejas.verdadoreto.util;

/**
 * Enum representing the possible states of the game state machine.
 *
 * <p>State transitions follow this general flow:</p>
 * <ul>
 *   <li>{@link #SETUP} → {@link #CHOOSING}</li>
 *   <li>{@link #CHOOSING} → {@link #SHOWING_CARD}</li>
 *   <li>{@link #SHOWING_CARD} → {@link #WAITING_RESPONSE}</li>
 *   <li>{@link #WAITING_RESPONSE} → {@link #TURN_COMPLETE} or {@link #CARD_REJECTED}</li>
 *   <li>{@link #TURN_COMPLETE} → {@link #CHOOSING} or {@link #GAME_OVER}</li>
 *   <li>{@link #CARD_REJECTED} → {@link #CHOOSING}</li>
 * </ul>
 *
 * @author Verdad o Reto para Parejas
 */
public enum GameState {

    /** Initial setup before the game begins. */
    SETUP,

    /** Player is choosing between Verdad or Reto. */
    CHOOSING,

    /** A card is being revealed with flip animation. */
    SHOWING_CARD,

    /** Waiting for the player to accept or reject the card. */
    WAITING_RESPONSE,

    /** The current turn has been completed successfully. */
    TURN_COMPLETE,

    /** The player rejected the card (penalty applied). */
    CARD_REJECTED,

    /** The game session has ended. */
    GAME_OVER
}
