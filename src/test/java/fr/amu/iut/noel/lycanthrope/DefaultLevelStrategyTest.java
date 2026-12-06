package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DefaultLevelStrategyTest {

    @Test
    void testLevelOfWithoutRankAndFactor() {
        DefaultLevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf adult = new Werewolf("Fenrir", Gender.MALE, 5, 20, 0.2, strategy);

        // Adult (coeff 1.0) * 20 + 2 * 0 + 0 = 20.0
        assertEquals(20.0, adult.level());
    }

    @Test
    void testLevelOfWithRankAndDominationFactor() {
        DefaultLevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf wolf = new Werewolf("Skoll", Gender.FEMALE, 5, 10, 0.1, strategy);
        wolf.setDominationFactor(2);
        wolf.setRank(Rank.ALPHA);

        double expectedBonus = (Rank.OMEGA.ordinal() - Rank.ALPHA.ordinal()) * 0.5;
        double expected = 1.0 * 10 + 2.0 * 2 + expectedBonus;

        assertEquals(expected, wolf.level());
    }

    @Test
    void testLevelOfYoungAndOld() {
        DefaultLevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf pup = new Werewolf("Pup", Gender.MALE, 1, 10, 0.2, strategy);
        Werewolf old = new Werewolf("Old", Gender.MALE, 12, 10, 0.2, strategy);

        assertEquals(5.0, pup.level());

        assertEquals(7.0, old.level());
    }
}