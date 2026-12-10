package fr.amu.iut.noel.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.building.Confectionery;
import fr.amu.iut.noel.building.Workshop;
import fr.amu.iut.noel.character.Imp;
import fr.amu.iut.noel.character.PranksterImp;
import fr.amu.iut.noel.exception.VillageException;

class SantaVillageTest {

    @Test
    void addBuildingAndCountOccupants() throws Exception {
        SantaVillage village = new SantaVillage(200.0, 20);
        Workshop workshop = new Workshop(80.0, 10);
        Confectionery confectionery = new Confectionery(50.0, 5);

        village.addBuilding(workshop);
        village.addBuilding(confectionery);

        Imp imp = new PranksterImp("Lutin", Gender.MALE, 40);
        workshop.addOccupant(imp);

        assertEquals(2, village.getBuildings().size());
        assertEquals(1, village.getTotalOccupants());
    }

    @Test
    void addBuildingRejectsWhenLimitsExceeded() throws Exception {
        SantaVillage village = new SantaVillage(100.0, 10);
        village.addBuilding(new Workshop(80.0, 8));

        assertThrows(VillageException.class, () -> village.addBuilding(new Confectionery(30.0, 2)));
        assertThrows(VillageException.class, () -> village.addBuilding(new Confectionery(10.0, 5)));
    }
}
