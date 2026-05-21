package com.parejas.verdadoreto.util;

/**
 * Application-wide constants for intent keys, validation limits,
 * and other shared configuration values.
 *
 * <p>This is a utility class and cannot be instantiated.</p>
 *
 * @author Verdad o Reto para Parejas
 */
public final class Constants {

    /** Prevents instantiation of this utility class. */
    private Constants() {
        // No instances
    }

    // ── Intent keys for GameActivity ──

    /** Intent key for the first player's name (setup → game). */
    public static final String INTENT_KEY_PLAYER_ONE_NAME = "p1_name";
    public static final String INTENT_KEY_PLAYER_TWO_NAME = "p2_name";
    public static final String INTENT_KEY_INTENSITY_LEVEL = "intensity_level";
    public static final String INTENT_KEY_ROUNDS_PER_LEVEL = "rounds_per_level";

    // ── Intent keys for ResultsActivity ──

    /** Intent key for player one's rejection count (game → results). */
    public static final String INTENT_KEY_P1_REJECTIONS = "p1_rejections";

    /** Intent key for player two's rejection count (game → results). */
    public static final String INTENT_KEY_P2_REJECTIONS = "p2_rejections";

    /** Intent key for total rounds played (game → results). */
    public static final String INTENT_KEY_ROUNDS_PLAYED = "rounds_played";

    /** Intent key for player one's name (game → results). */
    public static final String INTENT_KEY_P1_NAME = "p1_name";

    /** Intent key for player two's name (game → results). */
    public static final String INTENT_KEY_P2_NAME = "p2_name";

    // ── Validation limits ──

    /** Minimum allowed length for a player name. */
    public static final int MIN_NAME_LENGTH = 2;

    /** Maximum allowed length for a player name. */
    public static final int MAX_NAME_LENGTH = 20;
}
