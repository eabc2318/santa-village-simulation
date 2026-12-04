package fr.amu.iut.noel.lycanthrope;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RankTest {

    @Test
    void testGetSymbol() {
        assertEquals('α', Rank.ALPHA.getSymbol());
        assertEquals('β', Rank.BETA.getSymbol());
        assertEquals('ω', Rank.OMEGA.getSymbol());
    }

    @Test
    void testDominates() {
        assertTrue(Rank.ALPHA.dominates(Rank.BETA));
        assertTrue(Rank.GAMMA.dominates(Rank.OMEGA));
        assertFalse(Rank.OMEGA.dominates(Rank.ALPHA));
        assertFalse(Rank.BETA.dominates(Rank.BETA));
    }

    @Test
    void testGetHigherRank() {
        assertNull(Rank.ALPHA.getHigherRank());
        assertEquals(Rank.ALPHA, Rank.BETA.getHigherRank());
        assertEquals(Rank.PSI, Rank.OMEGA.getHigherRank());
    }
}