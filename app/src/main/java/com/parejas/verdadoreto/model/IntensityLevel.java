package com.parejas.verdadoreto.model;

/**
 * Enum representing the four intensity levels of the game,
 * ordered from mildest to most intense.
 *
 * <p>Each level has a display name (Spanish), an API value that
 * matches the Supabase column, and an emoji indicator.</p>
 *
 * <p>Levels escalate in order:
 * INOCENTE → COQUETO → ATREVIDO → SIN_LIMITES</p>
 *
 * @author Verdad o Reto para Parejas
 */
public enum IntensityLevel {

    INOCENTE("Inocente", 1, "\uD83D\uDFE2"),
    COQUETO("Coqueto", 2, "\uD83D\uDFE1"),
    ATREVIDO("Atrevido", 3, "\uD83D\uDFE0"),
    SIN_LIMITES("Sin Límites", 4, "\uD83D\uDD34");

    private final String displayName;
    private final int apiValue;
    private final String emoji;

    IntensityLevel(String displayName, int apiValue, String emoji) {
        this.displayName = displayName;
        this.apiValue = apiValue;
        this.emoji = emoji;
    }

    /**
     * Returns the Spanish display name for this intensity level.
     *
     * @return the human-readable display name
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Returns the API value used in Supabase queries.
     *
     * @return the API-compatible int value
     */
    public int getApiValue() {
        return apiValue;
    }

    /**
     * Returns the emoji icon representing this intensity level.
     *
     * @return the emoji string
     */
    public String getEmoji() {
        return emoji;
    }

    /**
     * Resolves an {@link IntensityLevel} from its API int value.
     *
     * @param value the API value to match (e.g. 1)
     * @return the matching {@link IntensityLevel}, or {@code null} if no match
     */
    public static IntensityLevel fromApiValue(int value) {
        for (IntensityLevel level : values()) {
            if (level.apiValue == value) {
                return level;
            }
        }
        return null;
    }

    /**
     * Returns the next escalation level in the intensity order.
     *
     * @return the next {@link IntensityLevel}, or {@code null}
     *         if this is already {@link #SIN_LIMITES}
     */
    public IntensityLevel getNextLevel() {
        int nextOrdinal = this.ordinal() + 1;
        IntensityLevel[] levels = values();

        if (nextOrdinal >= levels.length) {
            return null;
        }
        return levels[nextOrdinal];
    }
}
