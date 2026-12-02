package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DominationHowlTest {

    @Test
    void testDescribe() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf attacker = new Werewolf("Mugen", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf target = new Werewolf("Kasumi Fuu", Gender.FEMALE, 5, 18, 0.1, strategy);

        DominationHowl howl = new DominationHowl(attacker, target);

        assertEquals("Mugen howls: domination over Kasumi Fuu", howl.describe());
    }
}