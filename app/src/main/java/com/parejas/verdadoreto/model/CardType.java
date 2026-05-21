package com.parejas.verdadoreto.model;

/**
 * Enum representing the two types of cards available in the game.
 *
 * <p>Each card is either a "Verdad" (Truth) or a "Reto" (Dare),
 * and carries a human-readable display name in Spanish.</p>
 *
 * @author Verdad o Reto para Parejas
 */
public enum CardType {

    VERDAD("Verdad"),
    RETO("Reto");

    private final String displayName;

    CardType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the Spanish display name for this card type.
     *
     * @return the human-readable display name
     */
    public String getDisplayName() {
        return displayName;
    }
}
