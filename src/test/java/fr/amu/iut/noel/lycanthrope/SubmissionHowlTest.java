package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SubmissionHowlTest {

    @Test
    void testSubmissionHowl() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf emitter = new Werewolf("Orihime", Gender.FEMALE, 5, 12, 0.1, strategy);
        Werewolf target = new Werewolf("Ichigo", Gender.MALE, 6, 20, 0.2, strategy);
        SubmissionHowl howl = new SubmissionHowl(emitter, target);

        assertEquals(emitter, howl.emitter());
        assertEquals(target, howl.target());
        assertEquals("Orihime howls: submission to Ichigo", howl.describe());
    }
}