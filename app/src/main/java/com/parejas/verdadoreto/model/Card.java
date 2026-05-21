package com.parejas.verdadoreto.model;

import com.google.gson.annotations.SerializedName;

/**
 * Represents a single game card fetched from Supabase.
 *
 * <p>Raw string values ({@code typeValue}, {@code levelValue}) are
 * deserialized by Gson and lazily converted to their respective
 * enum types on first access.</p>
 *
 * @author Verdad o Reto para Parejas
 */
public class Card {

    @SerializedName("id")
    private int id;

    @SerializedName("texto_reto")
    private String text;

    @SerializedName("tipo")
    private String typeValue;

    @SerializedName("nivel_intensidad")
    private int levelValue;

    private transient CardType cardType;
    private transient IntensityLevel intensityLevel;

    /**
     * Returns the unique identifier of this card.
     *
     * @return the card ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the display text of this card.
     *
     * @return the card text
     */
    public String getText() {
        return text;
    }

    /**
     * Returns the {@link CardType} by lazily parsing the raw
     * {@code typeValue} string from the API.
     *
     * @return the parsed {@link CardType}, or {@code null} if
     *         the value does not match any known type
     */
    public CardType getCardType() {
        if (cardType != null) {
            return cardType;
        }
        if (typeValue == null) {
            return null;
        }
        try {
            cardType = CardType.valueOf(typeValue.toUpperCase());
        } catch (IllegalArgumentException e) {
            cardType = null;
        }
        return cardType;
    }

    /**
     * Returns the {@link IntensityLevel} by lazily parsing the raw
     * {@code levelValue} string from the API.
     *
     * @return the parsed {@link IntensityLevel}, or {@code null} if
     *         the value does not match any known level
     */
    public IntensityLevel getIntensityLevel() {
        if (intensityLevel != null) {
            return intensityLevel;
        }
        intensityLevel = IntensityLevel.fromApiValue(levelValue);
        return intensityLevel;
    }
}
