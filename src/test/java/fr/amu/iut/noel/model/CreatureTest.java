package fr.amu.iut.noel.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.creatures.LivingSnowman;

public class CreatureTest {
    @Test
    void creature_witnessPrank() {
        Creature creature = new LivingSnowman("Bob", Gender.MALE, 19);
        creature.setXmasMagic(81);
        assertEquals(creature.getXmasMagic(), 81);
        creature.witnessPrank(Prank.MAGIC_MILK);
        assertEquals(creature.getXmasMagic(), 81-Actor.PRANK_MAGIC);
    }
}
