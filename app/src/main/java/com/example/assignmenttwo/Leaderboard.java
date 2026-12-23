package com.example.assignmenttwo;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Leaderboard of the current app session.
 *
 * <p>This is a singleton: {@link #getInstance()} always returns the same object, so the
 * score submitted on the player screen is still there when the leaderboard screen opens.
 * Only the best {@link #MAX_LEADERBOARD_SIZE} scores are kept, highest first.</p>
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /** Returns the single Leaderboard instance, creating it the first time. */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player, re-sorts the table by score (highest first) and drops the
     * lowest score when more than five players are present.
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        Collections.sort(leaderboard,
                (first, second) -> Integer.compare(second.getPlayerScore(), first.getPlayerScore()));
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /** The players on the leaderboard, highest score first. */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
