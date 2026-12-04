package fr.amu.iut.noel.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.character.VisitingChild;

public class HumanoidTest {
    @Test
    void humanoid_witnessPrank() {
        Humanoid humanoid = new VisitingChild("Alice", Gender.FEMALE, 19);
        humanoid.setXmasMagic(81);
        assertEquals(humanoid.getXmasMagic(), 81);
        humanoid.witnessPrank(Prank.MAGIC_MILK);
        assertEquals(humanoid.getXmasMagic(), 81+Actor.PRANK_MAGIC);
    }
}
