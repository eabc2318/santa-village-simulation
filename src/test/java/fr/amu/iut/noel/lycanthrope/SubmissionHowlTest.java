package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        assertTrue(howl.toString().contains("SubmissionHowl"));
    }

    @Test
    void testEqualsAndHashCode() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf emitter1 = new Werewolf("Orihime", Gender.FEMALE, 5, 12, 0.1, strategy);
        Werewolf target1 = new Werewolf("Ichigo", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf emitter2 = new Werewolf("Rukia", Gender.FEMALE, 5, 14, 0.1, strategy);
        Werewolf target2 = new Werewolf("Renji", Gender.MALE, 6, 18, 0.2, strategy);

        SubmissionHowl h1 = new SubmissionHowl(emitter1, target1);
        SubmissionHowl h1Same = new SubmissionHowl(emitter1, target1);
        SubmissionHowl diffEmitter = new SubmissionHowl(emitter2, target1);
        SubmissionHowl diffTarget = new SubmissionHowl(emitter1, target2);

        assertEquals(h1, h1);
        assertEquals(h1, h1Same);
        assertEquals(h1.hashCode(), h1Same.hashCode());
        assertNotEquals(h1, diffEmitter);
        assertNotEquals(h1, diffTarget);
        assertNotEquals(h1, "not a howl");
        assertNotEquals(h1, null);
    }
}