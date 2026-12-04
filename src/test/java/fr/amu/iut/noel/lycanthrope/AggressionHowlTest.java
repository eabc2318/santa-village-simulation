package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AggressionHowlTest {

    @Test
    void testAggressionHowl() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf emitter = new Werewolf("Mugen", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf target = new Werewolf("Kasumi Fuu", Gender.FEMALE, 5, 18, 0.1, strategy);
        AggressionHowl howl = new AggressionHowl(emitter, target);

        assertEquals(emitter, howl.emitter());
        assertEquals(target, howl.target());
        assertEquals("Mugen howls: aggression towards Kasumi Fuu", howl.describe());
        assertTrue(howl.toString().contains("AggressionHowl"));
    }

    @Test
    void testEqualsAndHashCode() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf emitter1 = new Werewolf("Mugen", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf target1 = new Werewolf("Kasumi Fuu", Gender.FEMALE, 5, 18, 0.1, strategy);
        Werewolf emitter2 = new Werewolf("Jin", Gender.MALE, 6, 22, 0.1, strategy);
        Werewolf target2 = new Werewolf("Momo", Gender.FEMALE, 4, 15, 0.1, strategy);

        AggressionHowl h1 = new AggressionHowl(emitter1, target1);
        AggressionHowl h1Same = new AggressionHowl(emitter1, target1);
        AggressionHowl diffEmitter = new AggressionHowl(emitter2, target1);
        AggressionHowl diffTarget = new AggressionHowl(emitter1, target2);

        assertEquals(h1, h1);
        assertEquals(h1, h1Same);
        assertEquals(h1.hashCode(), h1Same.hashCode());
        assertNotEquals(h1, diffEmitter);
        assertNotEquals(h1, diffTarget);
        assertNotEquals(h1, "not a howl");
        assertNotEquals(h1, null);
    }
}