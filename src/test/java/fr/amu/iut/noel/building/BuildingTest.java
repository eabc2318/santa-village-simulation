package fr.amu.iut.noel.building;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.character.Imp;
import fr.amu.iut.noel.character.PostalElf;
import fr.amu.iut.noel.character.PranksterImp;
import fr.amu.iut.noel.creatures.Reindeer;
import fr.amu.iut.noel.creatures.Lycanthrope;
import fr.amu.iut.noel.exception.BuildingFullException;
import fr.amu.iut.noel.exception.BuildingNotCleanableException;
import fr.amu.iut.noel.exception.InsufficientFoodException;
import fr.amu.iut.noel.exception.InvalidBuildingAccessException;
import fr.amu.iut.noel.lycanthrope.DefaultLevelStrategy;
import fr.amu.iut.noel.lycanthrope.Werewolf;
import fr.amu.iut.noel.model.Cleanliness;
import fr.amu.iut.noel.model.FoodType;
import fr.amu.iut.noel.model.Gender;

class BuildingTest {

    @Test
    void workshopAcceptsImpsAndRejectsOthers() throws Exception {
        Workshop workshop = new Workshop(80.0, 1);
        Imp imp = new PranksterImp("Lutin", Gender.MALE, 40);
        PostalElf elf = new PostalElf("Postier", Gender.FEMALE, 30);

        workshop.addOccupant(imp);
        assertEquals(1, workshop.getOccupantCount());
        assertThrows(InvalidBuildingAccessException.class, () -> workshop.addOccupant(elf));

        Imp extraImp = new PranksterImp("Lutin2", Gender.MALE, 45);
        assertThrows(BuildingFullException.class, () -> workshop.addOccupant(extraImp));
    }

    @Test
    void dormitoryEnforcesGender() throws Exception {
        Dormitory femaleDorm = new Dormitory(60.0, 5, Gender.FEMALE);
        PostalElf femaleElf = new PostalElf("Elodie", Gender.FEMALE, 25);
        PostalElf maleElf = new PostalElf("Lucas", Gender.MALE, 25);

        femaleDorm.addOccupant(femaleElf);
        assertEquals(1, femaleDorm.getOccupantCount());
        assertThrows(InvalidBuildingAccessException.class, () -> femaleDorm.addOccupant(maleElf));
    }

    @Test
    void enclosureAcceptsOnlyMatchingSpecies() throws Exception {
        Enclosure<Reindeer> reindeerPark = new Enclosure<>(100.0, 5, Reindeer.class, true);
        Reindeer rudolph = new Reindeer("Rudolph", Gender.MALE, 6);
        Lycanthrope wolf = new Werewolf("Fenrir", Gender.MALE, 18, 1, 0.5, new DefaultLevelStrategy());

        reindeerPark.addOccupant(rudolph);
        assertTrue(reindeerPark.isOpen());
        assertEquals(1, reindeerPark.getOccupantCount());
        assertThrows(InvalidBuildingAccessException.class, () -> reindeerPark.addOccupant(wolf));
    }

    @Test
    void storageReserveManagesFoodStock() throws Exception {
        StorageReserve reserve = new StorageReserve(40.0, 15);
        reserve.addFood(FoodType.BISCUIT, 10);
        reserve.addFood(FoodType.BISCUIT, 20);
        assertEquals(15, reserve.getQuantity(FoodType.BISCUIT));
        assertEquals(15, reserve.getTotalFoodCount());

        reserve.takeFood(FoodType.BISCUIT, 5);
        assertEquals(10, reserve.getQuantity(FoodType.BISCUIT));
        assertEquals(10, reserve.getTotalFoodCount());
        assertThrows(InsufficientFoodException.class, () -> reserve.takeFood(FoodType.BISCUIT, 20));
    }

    @Test
    void cleanRequiresDirtyAndEmptyBuilding() throws Exception {
        Confectionery confectionery = new Confectionery(50.0, 5);
        Imp imp = new PranksterImp("Gourmand", Gender.MALE, 35);

        assertThrows(BuildingNotCleanableException.class, confectionery::clean);

        confectionery.setCleanliness(Cleanliness.BAD);
        confectionery.addOccupant(imp);
        assertThrows(BuildingNotCleanableException.class, confectionery::clean);

        confectionery.removeOccupant(imp);
        confectionery.clean();
        assertEquals(Cleanliness.GOOD, confectionery.getCleanliness());
    }

    @Test
    void singletonsAndIdsWork() {
        assertSame(SantaHouse.getInstance(), SantaHouse.getInstance());
        assertSame(ClockTower.getInstance(), ClockTower.getInstance());
        assertFalse(SantaHouse.getInstance().canAccept(new Reindeer("Comet", Gender.MALE, 4)));

        ClockTower.getInstance().setTotalChristmasMagic(0);
        ClockTower.getInstance().addChristmasMagic(50);
        assertEquals(50, ClockTower.getInstance().getTotalChristmasMagic());

        assertTrue(SantaHouse.getInstance().getId() > 0);
        assertTrue(SantaHouse.getInstance().toString().contains("SantaHouse"));
    }
}
