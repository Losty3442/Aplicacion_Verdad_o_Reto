package com.parejas.verdadoreto.controller;

import com.parejas.verdadoreto.model.GameSession;
import com.parejas.verdadoreto.model.Player;

/**
 * Handles session-level statistics and summary computations.
 * Keeps GameController focused on flow rather than result analysis.
 */
public class SessionController {

    /**
     * Determines the winner based on who has fewer rejections.
     *
     * @param session the completed game session
     * @return winner's name, or {@code null} if tied
     */
    public String getWinnerName(GameSession session) {
        if (isTie(session)) {
            return null;
        }

        Player p1 = session.getPlayerOne();
        Player p2 = session.getPlayerTwo();

        return (p1.getRejectionCount() < p2.getRejectionCount())
                ? p1.getName()
                : p2.getName();
    }

    /**
     * Checks whether both players have equal rejection counts.
     *
     * @param session the game session to evaluate
     * @return {@code true} if both players rejected the same number of cards
     */
    public boolean isTie(GameSession session) {
        int p1Rejections = session.getPlayerOne().getRejectionCount();
        int p2Rejections = session.getPlayerTwo().getRejectionCount();
        return p1Rejections == p2Rejections;
    }
}
