package fr.amu.iut.noel.lycanthrope;

import java.util.Optional;
import fr.amu.iut.noel.model.Creature;
import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void testThinksWeakerOrEqual() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf attacker = new Werewolf("Fenrir", Gender.MALE, 5, 10, 0.5, strategy);
        Werewolf equal = new Werewolf("Skoll", Gender.FEMALE, 5, 10, 0.1, strategy);
        Werewolf slightlyStronger = new Werewolf("Hati", Gender.MALE, 5, 15, 0.1, strategy);
        Werewolf muchStronger = new Werewolf("Loki", Gender.MALE, 5, 25, 0.1, strategy);

        assertTrue(attacker.thinksWeakerOrEqual(equal));
        assertTrue(attacker.thinksWeakerOrEqual(slightlyStronger));
        assertFalse(attacker.thinksWeakerOrEqual(muchStronger));
    }

    @Test
    void testDepartureProbability() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf weak = new Werewolf("Weak", Gender.MALE, 1, 2, 0.1, strategy);
        Werewolf strong = new Werewolf("Strong", Gender.MALE, 6, 100, 0.1, strategy);

        assertTrue(weak.departureProbability() >= 0.05 && weak.departureProbability() <= 0.5);
        assertEquals(0.05, strong.departureProbability());
    }

    @Test
    void testDescribe() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf loner = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, strategy);
        String lonerDesc = loner.describe();
        assertTrue(lonerDesc.contains("Fenrir"));
        assertTrue(lonerDesc.contains("loner"));

        loner.setRank(Rank.ALPHA);
        String alphaDesc = loner.describe();
        assertTrue(alphaDesc.contains("α"));
    }

    @Test
    void testHowlAndOnHowl() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf w1 = new Werewolf("Fenrir", Gender.MALE, 5, 20, 0.2, strategy);
        Werewolf w2 = new Werewolf("Skoll", Gender.FEMALE, 5, 18, 0.1, strategy);
        Werewolf pup = new Werewolf("Pup", Gender.MALE, 1, 5, 0.1, strategy);
        Werewolf other = new Werewolf("Other", Gender.MALE, 5, 15, 0.1, strategy);

        Pack pack = new Pack(null, strategy);
        pack.addMember(w1);
        pack.addMember(w2);
        pack.addMember(pup);

        assertThrows(IllegalArgumentException.class, () -> w1.howl(new PackHowl(w2, false)));

        assertDoesNotThrow(() -> w1.howl(new PackHowl(w1, false)));
        assertDoesNotThrow(() -> w2.onHowl(new DominationHowl(w1, w2)));
        assertDoesNotThrow(() -> w2.onHowl(new SubmissionHowl(w1, w2)));
        assertDoesNotThrow(() -> w2.onHowl(new AggressionHowl(w1, w2)));
        assertDoesNotThrow(() -> w2.onHowl(new PackHowl(w2, false)));
        assertDoesNotThrow(() -> pup.onHowl(new PackHowl(w1, false)));
        assertDoesNotThrow(() -> other.onHowl(new PackHowl(w1, false)));
    }

    @Test
    void testLeavePackAndTransformIntoHuman() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, strategy);
        Pack pack = new Pack(null, strategy);

        wolf.leavePack();
        assertTrue(wolf.isLoner());

        pack.addMember(wolf);
        assertFalse(wolf.isLoner());

        wolf.leavePack();
        assertTrue(wolf.isLoner());
        assertFalse(pack.getMembers().contains(wolf));

        pack.addMember(wolf);
        for (int i = 0; i < 200; i++) {
            Optional<Creature> result = wolf.transformIntoHuman();
            assertNotNull(result);
        }
    }

    @Test
    void testAgeOneYearAndRelaxDominationFactor() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf young = new Werewolf("Pup", Gender.MALE, 1, 10, 0.2, strategy);
        young.ageOneYear();
        assertEquals(2, young.getAgeYears());
        assertEquals(12, young.getStrength());

        Werewolf old = new Werewolf("Elder", Gender.FEMALE, 10, 20, 0.2, strategy);
        old.ageOneYear();
        assertEquals(11, old.getAgeYears());
        assertEquals(19, old.getStrength());

        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, strategy);
        wolf.setDominationFactor(3);
        for (int i = 0; i < 100; i++) {
            wolf.relaxDominationFactor();
        }
        assertTrue(wolf.getDominationFactor() >= 0 && wolf.getDominationFactor() <= 3);
    }
}