package fr.amu.iut.noel.character;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;

public class VisitingChildTest {
    @Test
    void VisitingChild_entertain() {
        VisitingChild visitingChild = new VisitingChild("Morty", Gender.MALE, 23);
        assertEquals(visitingChild.getXmasMagic(), 0);
        visitingChild.entertain();
        assertEquals(visitingChild.getXmasMagic(), Actor.ACTIVITY_MAGIC*2);
        visitingChild.entertain();
        assertEquals(visitingChild.getXmasMagic(), Actor.ACTIVITY_MAGIC*4);
    }
}