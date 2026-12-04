package fr.amu.iut.noel.character;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;

public class ImpTest {
    @Test
    void imp_entertain() {
        Imp imp = new PranksterImp("Freddy", Gender.MALE, 48);
        assertEquals(imp.getXmasMagic(), 0);
        imp.entertain();
        assertEquals(imp.getXmasMagic(), Actor.ACTIVITY_MAGIC);
        imp.entertain();
        assertEquals(imp.getXmasMagic(), Actor.ACTIVITY_MAGIC*2);
    }

    @Test
    void impIsPrankster_SetGet() {
        Imp imp = new PranksterImp("Freddy", Gender.MALE, 48);
        assertEquals(imp.isPrankster(), false);
        imp.setPrankster(true);
        assertEquals(imp.isPrankster(), true);
        imp.setPrankster(false);
        assertEquals(imp.isPrankster(), false);
    }
}