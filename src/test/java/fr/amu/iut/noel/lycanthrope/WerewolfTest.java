package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WerewolfTest {

    @Test
    void testWerewolfBasics() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf pup = new Werewolf("Pup", Gender.MALE, 1, 5, 0.2, strategy);
        Werewolf adult = new Werewolf("Adult", Gender.FEMALE, 5, 15, 0.2, strategy);

        assertTrue(pup.isYoung());
        assertFalse(pup.canHear());
        assertTrue(pup.isLoner());

        assertTrue(adult.isAdult());
        assertTrue(adult.canHear());
        assertTrue(adult.level() > 0);

        adult.setRank(Rank.OMEGA);
        assertTrue(adult.isOmega());
        assertEquals(Rank.OMEGA, adult.getRank());
    }

    @Test
    void testStrengthGetterAndSetter() {
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, new DefaultLevelStrategy());
        assertEquals(15, wolf.getStrength());

        wolf.setStrength(25);
        assertEquals(25, wolf.getStrength());
    }

    @Test
    void testAgeGetterAndIncrement() {
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 3, 15, 0.2, new DefaultLevelStrategy());
        assertEquals(3, wolf.getAgeYears());

        wolf.incrementAge();
        assertEquals(4, wolf.getAgeYears());
    }

    @Test
    void testDominationFactorGetterSetterAndBounds() {
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, new DefaultLevelStrategy());
        assertEquals(0, wolf.getDominationFactor());

        wolf.setDominationFactor(4);
        assertEquals(4, wolf.getDominationFactor());

        wolf.setDominationFactor(50);
        assertEquals(Werewolf.MAX_FACTOR, wolf.getDominationFactor());

        wolf.setDominationFactor(-50);
        assertEquals(-Werewolf.MAX_FACTOR, wolf.getDominationFactor());
    }

    @Test
    void testRankGetterAndSetter() {
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, new DefaultLevelStrategy());
        assertNull(wolf.getRank());
        assertFalse(wolf.isOmega());

        wolf.setRank(Rank.OMEGA);
        assertEquals(Rank.OMEGA, wolf.getRank());
        assertTrue(wolf.isOmega());
    }

    @Test
    void testPackGetterSetterAndLonerStatus() {
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, new DefaultLevelStrategy());
        Pack pack = new Pack(null);

        assertNull(wolf.getPack());
        assertTrue(wolf.isLoner());

        wolf.setPack(pack);
        assertEquals(pack, wolf.getPack());
        assertFalse(wolf.isLoner());
    }

    @Test
    void testImpetuosityGetter() {
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.35, new DefaultLevelStrategy());
        assertEquals(0.35, wolf.getImpetuosity());
    }
}