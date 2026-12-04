package fr.amu.iut.noel.creatures;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;

public class NorthSpiritTest {
    @Test
    void northSpirit_entertain() {
        NorthSpirit mNorthSpirit = new NorthSpirit("Frosty", Gender.MALE, 108);
        assertEquals(mNorthSpirit.getXmasMagic(), 0);
        mNorthSpirit.entertain();
        assertEquals(mNorthSpirit.getXmasMagic(), Actor.ACTIVITY_MAGIC);
        mNorthSpirit.entertain();
        assertEquals(mNorthSpirit.getXmasMagic(), Actor.ACTIVITY_MAGIC*2);
    }
}