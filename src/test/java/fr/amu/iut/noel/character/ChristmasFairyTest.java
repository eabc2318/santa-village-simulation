package fr.amu.iut.noel.character;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;

public class ChristmasFairyTest {
    @Test
    void christmasFairy_entertain() {
        ChristmasFairy xmasFairy = new ChristmasFairy("Alicia", Gender.FEMALE, 19);
        assertEquals(xmasFairy.getXmasMagic(), 0);
        xmasFairy.entertain();
        assertEquals(xmasFairy.getXmasMagic(), Actor.ACTIVITY_MAGIC);
        xmasFairy.entertain();
        assertEquals(xmasFairy.getXmasMagic(), Actor.ACTIVITY_MAGIC*2);
    }
}