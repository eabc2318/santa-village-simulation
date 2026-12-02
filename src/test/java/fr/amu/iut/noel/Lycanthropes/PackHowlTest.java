package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PackHowlTest {

    @Test
    void testDescribe() {
        Werewolf wolf = new Werewolf("Hikari", Gender.MALE, 6, 20, 0.2, new DefaultLevelStrategy());

        assertEquals("Fenrir howls: pack belonging", new PackHowl(wolf, false).describe());
        assertEquals("Fenrir howls: pack belonging (reply)", new PackHowl(wolf, true).describe());
    }
}
