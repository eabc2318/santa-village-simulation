package fr.amu.iut.noel.creatures;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.lycanthrope.DefaultLevelStrategy;
import fr.amu.iut.noel.lycanthrope.Werewolf;
import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;

public class LycanthropeTest {
    @Test
    void lycanthrope_entertain() {
        Lycanthrope mLycanthrope = new Werewolf("Neil", Gender.MALE, 18, 1, 0.5, new DefaultLevelStrategy());
        assertEquals(mLycanthrope.getXmasMagic(), 0);
        mLycanthrope.entertain();
        assertEquals(mLycanthrope.getXmasMagic(), Actor.ACTIVITY_MAGIC);
        mLycanthrope.entertain();
        assertEquals(mLycanthrope.getXmasMagic(), Actor.ACTIVITY_MAGIC*2);
    }
}