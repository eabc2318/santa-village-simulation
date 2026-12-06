package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PackHowlTest {

    @Test
    void testAccessorsAndDescribe() {
        Werewolf wolf = new Werewolf("Hikari", Gender.MALE, 6, 20, 0.2, new DefaultLevelStrategy());

        PackHowl initial = new PackHowl(wolf, false);
        PackHowl reply = new PackHowl(wolf, true);

        assertEquals(wolf, initial.emitter());
        assertFalse(initial.reply());
        assertEquals("Hikari howls: pack belonging", initial.describe());

        assertEquals(wolf, reply.emitter());
        assertTrue(reply.reply());
        assertEquals("Hikari howls: pack belonging (reply)", reply.describe());
        assertTrue(initial.toString().contains("PackHowl"));
    }

    @Test
    void testEqualsAndHashCode() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf wolf1 = new Werewolf("Hikari", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf wolf2 = new Werewolf("Asuka", Gender.FEMALE, 5, 18, 0.1, strategy);

        PackHowl h1 = new PackHowl(wolf1, false);
        PackHowl h1Same = new PackHowl(wolf1, false);
        PackHowl diffReply = new PackHowl(wolf1, true);
        PackHowl diffEmitter = new PackHowl(wolf2, false);

        assertEquals(h1, h1);
        assertEquals(h1, h1Same);
        assertEquals(h1.hashCode(), h1Same.hashCode());
        assertNotEquals(h1, diffReply);
        assertNotEquals(h1, diffEmitter);
        assertNotEquals(h1, "not a howl");
        assertNotEquals(h1, null);
    }
}