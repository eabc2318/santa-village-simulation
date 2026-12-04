package fr.amu.iut.noel.creatures;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;

public class LivingSnowmanTest {
    @Test
    void livingSnowman_entertain() {
        LivingSnowman livingSnowman = new LivingSnowman("Neil", Gender.MALE, 18);
        assertEquals(livingSnowman.getXmasMagic(), 0);
        livingSnowman.entertain();
        assertEquals(livingSnowman.getXmasMagic(), Actor.ACTIVITY_MAGIC);
        livingSnowman.entertain();
        assertEquals(livingSnowman.getXmasMagic(), Actor.ACTIVITY_MAGIC*2);
    }
}