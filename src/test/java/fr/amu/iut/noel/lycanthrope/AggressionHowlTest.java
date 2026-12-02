package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    }
}