package fr.amu.iut.noel.lycanthrope;

import java.util.List;
import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AlphaPairTest {

    @Test
    void testGettersAndDescribe() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf male = new Werewolf("Fenrir", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf female = new Werewolf("Skoll", Gender.FEMALE, 5, 18, 0.1, strategy);
        AlphaPair pair = new AlphaPair(male, female);

        assertEquals(male, pair.male());
        assertEquals(female, pair.female());
        assertEquals("Alpha pair: Fenrir ♂ & Skoll ♀", pair.describe());
    }

    @Test
    void testInvalidGendersThrowsException() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf m1 = new Werewolf("Fenrir", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf m2 = new Werewolf("Loki", Gender.MALE, 5, 18, 0.1, strategy);
        Werewolf f1 = new Werewolf("Skoll", Gender.FEMALE, 5, 18, 0.1, strategy);

        assertThrows(IllegalArgumentException.class, () -> new AlphaPair(m1, m2));
        assertThrows(IllegalArgumentException.class, () -> new AlphaPair(f1, m1));
    }

    @Test
    void testReproduce() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf male = new Werewolf("Fenrir", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf female = new Werewolf("Skoll", Gender.FEMALE, 5, 18, 0.1, strategy);
        AlphaPair pair = new AlphaPair(male, female);

        assertTrue(pair.reproduce(strategy, 0).isEmpty());
        assertTrue(pair.reproduce(strategy, -2).isEmpty());

        List<Werewolf> pups = pair.reproduce(strategy, 4);
        assertTrue(pups.size() >= 1 && pups.size() <= 4);
        for (Werewolf pup : pups) {
            assertEquals(0, pup.getAgeYears());
            assertTrue(pup.getStrength() >= 1);
        }
    }
}