package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DominationHowlTest {

    @Test
    void testAccessorsAndDescribe() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf attacker = new Werewolf("Mugen", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf target = new Werewolf("Kasumi Fuu", Gender.FEMALE, 5, 18, 0.1, strategy);

        DominationHowl howl = new DominationHowl(attacker, target);

        assertEquals(attacker, howl.emitter());
        assertEquals(target, howl.target());
        assertEquals("Mugen howls: domination over Kasumi Fuu", howl.describe());
        assertTrue(howl.toString().contains("DominationHowl"));
    }

    @Test
    void testEqualsAndHashCode() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf attacker1 = new Werewolf("Mugen", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf target1 = new Werewolf("Kasumi Fuu", Gender.FEMALE, 5, 18, 0.1, strategy);
        Werewolf attacker2 = new Werewolf("Jin", Gender.MALE, 6, 22, 0.1, strategy);
        Werewolf target2 = new Werewolf("Momo", Gender.FEMALE, 4, 15, 0.1, strategy);

        DominationHowl h1 = new DominationHowl(attacker1, target1);
        DominationHowl h1Same = new DominationHowl(attacker1, target1);
        DominationHowl diffEmitter = new DominationHowl(attacker2, target1);
        DominationHowl diffTarget = new WerewolfAndDominationHelper(attacker1, target2);

        assertEquals(h1, h1);
        assertEquals(h1, h1Same);
        assertEquals(h1.hashCode(), h1Same.hashCode());
        assertNotEquals(h1, diffEmitter);
        assertNotEquals(h1, diffTarget);
        assertNotEquals(h1, "not a howl");
        assertNotEquals(h1, null);
    }

    private static final class WerewolfAndDominationHelper extends DominationHowl {
        WerewolfAndDominationHelper(Werewolf emitter, Werewolf target) {
            super(emitter, target);
        }
    }
}