package com.example.assignmenttwo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Test;

import java.util.ArrayList;

/**
 * Unit tests for the {@link Leaderboard} singleton: entries are ordered highest score first
 * and only the best five are kept.
 */
public class LeaderboardTest {

    @Test
    public void singletonReturnsTheSameInstance() {
        assertSame(Leaderboard.getInstance(), Leaderboard.getInstance());
    }

    @Test
    public void keepsTheTopFiveScoresInDescendingOrder() {
        Leaderboard leaderboard = Leaderboard.getInstance();

        leaderboard.updateLeaderboard(new Player("P1", null, 10));
        leaderboard.updateLeaderboard(new Player("P2", null, 30));
        leaderboard.updateLeaderboard(new Player("P3", null, 20));
        leaderboard.updateLeaderboard(new Player("P4", null, 50));
        leaderboard.updateLeaderboard(new Player("P5", null, 5));
        leaderboard.updateLeaderboard(new Player("P6", null, 40));

        ArrayList<Player> players = leaderboard.getLeaderboard();

        assertEquals(5, players.size());
        assertEquals("P4", players.get(0).getPlayerName());
        assertEquals(50, players.get(0).getPlayerScore());
        assertEquals("P6", players.get(1).getPlayerName());
        assertEquals(40, players.get(1).getPlayerScore());
        assertEquals("P2", players.get(2).getPlayerName());
        assertEquals("P3", players.get(3).getPlayerName());
        assertEquals("P1", players.get(4).getPlayerName());
    }
}
