package fr.amu.iut.noel.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.building.Confectionery;
import fr.amu.iut.noel.building.Workshop;
import fr.amu.iut.noel.character.Imp;
import fr.amu.iut.noel.character.PranksterImp;
import fr.amu.iut.noel.exception.ActionLimitExceededException;
import fr.amu.iut.noel.model.Cleanliness;
import fr.amu.iut.noel.model.Gender;

class SantaClausTest {

    private SantaClaus santa;

    @BeforeEach
    void setUp() {
        santa = SantaClaus.getInstance();
        santa.setMaxActionsPerTurn(SantaClaus.DEFAULT_MAX_ACTIONS);
        santa.resetTurnActions();
    }

    @Test
    void singletonReturnsSameInstance() {
        assertSame(SantaClaus.getInstance(), santa);
    }

    @Test
    void actionsAreLimitedPerTurn() throws Exception {
        Workshop workshop = new Workshop(50.0, 5);
        santa.inspectBuilding(workshop);
        santa.inspectBuilding(workshop);
        santa.inspectBuilding(workshop);

        assertEquals(0, santa.getRemainingActions());
        assertThrows(ActionLimitExceededException.class, () -> santa.inspectBuilding(workshop));

        santa.resetTurnActions();
        assertEquals(SantaClaus.DEFAULT_MAX_ACTIONS, santa.getRemainingActions());
    }

    @Test
    void transferAndCleanWork() throws Exception {
        Workshop workshop = new Workshop(50.0, 5);
        Confectionery confectionery = new Confectionery(50.0, 5);
        Imp imp = new PranksterImp("Bricolo", Gender.MALE, 30);

        workshop.addOccupant(imp);
        santa.transferCharacter(imp, workshop, confectionery);

        assertEquals(0, workshop.getOccupantCount());
        assertEquals(1, confectionery.getOccupantCount());

        workshop.setCleanliness(Cleanliness.BAD);
        santa.requestCleaning(workshop);
        assertEquals(Cleanliness.GOOD, workshop.getCleanliness());
    }
}
