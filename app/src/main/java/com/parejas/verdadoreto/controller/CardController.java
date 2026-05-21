package com.parejas.verdadoreto.controller;

import com.parejas.verdadoreto.model.Card;
import com.parejas.verdadoreto.model.CardType;
import com.parejas.verdadoreto.model.IntensityLevel;
import com.parejas.verdadoreto.network.ApiCallback;
import com.parejas.verdadoreto.network.CardRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Manages the deck: loads cards from the network, tracks which ones
 * have been used, and serves the next random card of a given type/level.
 */
public class CardController {

    private List<Card> allCards = new ArrayList<>();
    private final Set<Integer> usedCardIds = new HashSet<>();
    private IntensityLevel currentLevel;
    private final CardRepository cardRepository;

    public CardController(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    /**
     * Fetches ALL cards from Supabase (called once at game start).
     */
    public void loadAllCards(ApiCallback<List<Card>> callback) {
        cardRepository.fetchAllCards(new ApiCallback<List<Card>>() {
            @Override
            public void onSuccess(List<Card> data) {
                allCards = new ArrayList<>(data);
                callback.onSuccess(data);
            }

            @Override
            public void onError(String errorMessage) {
                callback.onError(errorMessage);
            }
        });
    }

    /**
     * Returns a random unused card matching the given type and current level,
     * or {@code null} if none remain.
     */
    public Card getNextCard(CardType type) {
        List<Card> candidates = getFilteredCandidates(type, currentLevel);
        if (candidates.isEmpty()) {
            return null;
        }

        Collections.shuffle(candidates);
        Card chosen = candidates.get(0);
        usedCardIds.add(chosen.getId());
        return chosen;
    }

    public boolean hasCardsAvailable(CardType type) {
        return !getFilteredCandidates(type, currentLevel).isEmpty();
    }

    public boolean hasAnyCardsAtLevel(IntensityLevel level) {
        for (Card card : allCards) {
            if (card.getIntensityLevel() == level && !usedCardIds.contains(card.getId())) {
                return true;
            }
        }
        return false;
    }

    public void setCurrentLevel(IntensityLevel level) {
        this.currentLevel = level;
    }

    public void resetUsedCards() {
        usedCardIds.clear();
    }

    public int getAvailableCardCount() {
        int count = 0;
        for (Card card : allCards) {
            if (card.getIntensityLevel() == currentLevel
                    && !usedCardIds.contains(card.getId())) {
                count++;
            }
        }
        return count;
    }

    /* ── Private helper ─────────────────────────────────────── */

    private List<Card> getFilteredCandidates(CardType type, IntensityLevel level) {
        List<Card> result = new ArrayList<>();
        for (Card card : allCards) {
            boolean matchesType = card.getCardType() == type;
            boolean matchesLevel = card.getIntensityLevel() == level;
            boolean notUsed = !usedCardIds.contains(card.getId());
            if (matchesType && matchesLevel && notUsed) {
                result.add(card);
            }
        }
        return result;
    }
}
