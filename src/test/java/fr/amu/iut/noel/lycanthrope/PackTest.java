package fr.amu.iut.noel.lycanthrope;

import java.util.ArrayList;
import java.util.List;
import fr.amu.iut.noel.building.Building;
import fr.amu.iut.noel.exception.BuildingFullException;
import fr.amu.iut.noel.exception.InvalidBuildingAccessException;
import fr.amu.iut.noel.exception.NoAlphaPairException;
import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PackTest {

    private static Werewolf wolf(String name, Gender gender, int age, int strength, double impetuosity) {
        return new Werewolf(name, gender, age, strength, impetuosity, new DefaultLevelStrategy());
    }

    private static Building testBuilding(int capacity) {
        return new Building(100.0, capacity) {
            private final List<Actor> occupants = new ArrayList<>();

            @Override
            public boolean canAccept(Actor actor) {
                return actor instanceof Werewolf && occupants.size() < getCapacity();
            }

            @Override
            public List<Actor> getOccupants() {
                return occupants;
            }

            @Override
            public int getOccupantCount() {
                return occupants.size();
            }

            @Override
            public void addOccupant(Actor actor) throws BuildingFullException, InvalidBuildingAccessException {
                if (!canAccept(actor)) {
                    throw new BuildingFullException("Building is full");
                }
                occupants.add(actor);
            }

            @Override
            public boolean removeOccupant(Actor actor) {
                return occupants.remove(actor);
            }
        };
    }

    @Test
    void testPackHierarchyAndReproduction() throws NoAlphaPairException {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf male = wolf("Renji", Gender.MALE, 6, 20, 0.2);
        Werewolf female = wolf("Rukia", Gender.FEMALE, 5, 18, 0.1);

        Pack pack = new Pack(null, strategy);
        pack.createHierarchy(List.of(male, female));

        assertEquals(2, pack.getMembers().size());
        assertNotNull(pack.getAlphaPair());

        List<Werewolf> firstLitter = pack.reproduce();
        assertTrue(firstLitter.size() >= 1 && firstLitter.size() <= 7);
        assertTrue(pack.hasGivenBirth());

        List<Werewolf> secondLitter = pack.reproduce();
        assertFalse(secondLitter.isEmpty());
        assertEquals(Rank.GAMMA, secondLitter.get(0).getRank());
    }

    @Test
    void testReproduceWithoutAlphaPair() {
        Pack pack = new Pack(null);
        assertThrows(NoAlphaPairException.class, pack::reproduce);
    }

    @Test
    void testBuildingGetterAndBuildingIntegration() throws Exception {
        Pack packWithNullBuilding = new Pack(null);
        assertNull(packWithNullBuilding.getBuilding());

        Building building = testBuilding(2);
        Pack pack = new Pack(building);
        assertEquals(building, pack.getBuilding());

        Werewolf w1 = wolf("AlphaM", Gender.MALE, 6, 25, 0.2);
        Werewolf w2 = wolf("AlphaF", Gender.FEMALE, 5, 22, 0.2);
        Werewolf extra = wolf("Extra", Gender.MALE, 5, 15, 0.2);

        pack.addMember(w1);
        pack.addMember(w2);
        assertEquals(2, building.getOccupantCount());

        assertThrows(IllegalStateException.class, () -> pack.addMember(extra));

        pack.createHierarchy(List.of(w1, w2));
        List<Werewolf> pups = pack.reproduce();
        assertTrue(pups.isEmpty());

        pack.removeMember(w1);
        assertFalse(building.getOccupants().contains(w1));
    }

    @Test
    void testHasGivenBirthGetterAndSetter() {
        Pack pack = new Pack(null);
        assertFalse(pack.hasGivenBirth());

        pack.setHasGivenBirth(true);
        assertTrue(pack.hasGivenBirth());
    }

    @Test
    void testMembersAddAndRemove() {
        Werewolf wolf = wolf("Fenrir", Gender.MALE, 5, 15, 0.2);
        Pack pack = new Pack(null);

        assertTrue(pack.getMembers().isEmpty());

        pack.addMember(wolf);
        assertEquals(1, pack.getMembers().size());
        assertEquals(pack, wolf.getPack());

        pack.addMember(wolf);
        assertEquals(1, pack.getMembers().size());

        pack.removeMember(wolf);
        assertTrue(pack.getMembers().isEmpty());
        assertNull(wolf.getPack());
    }

    @Test
    void testAlphaPairEdgeCasesAndDescribe() {
        Werewolf male1 = wolf("Fenrir", Gender.MALE, 6, 25, 0.2);
        Werewolf female1 = wolf("Skoll", Gender.FEMALE, 5, 22, 0.1);
        Werewolf male2 = wolf("Hati", Gender.MALE, 5, 28, 0.3);
        Werewolf female2 = wolf("Freya", Gender.FEMALE, 5, 16, 0.1);
        Werewolf pup = wolf("Pup", Gender.MALE, 1, 8, 0.1);

        Pack pack = new Pack(null);
        assertNull(pack.getAlphaPair());
        assertTrue(pack.describe().contains("no alpha pair"));

        pack.addMember(male1);
        pack.formAlphaPair(male1);
        assertNull(pack.getAlphaPair());

        pack.removeMember(male1);
        pack.addMember(pup);
        pack.declareOmegas();
        pack.checkAlphaPair();
        assertNull(pack.getAlphaPair());

        pack.createHierarchy(List.of(male1, female1, male2, female2, pup));
        assertNotNull(pack.getAlphaPair());
        assertTrue(pack.describe().contains("5 werewolves"));
        assertTrue(pack.describeMembers().contains("Fenrir"));

        pack.checkAlphaPair();
        assertNotNull(pack.getAlphaPair().male());

        Werewolf currentMale = pack.getAlphaPair().male();
        currentMale.setRank(Rank.GAMMA);
        pack.formAlphaPair(male1);
        assertEquals(male1, pack.getAlphaPair().male());

        Werewolf currentFemale = pack.getAlphaPair().female();
        pack.removeMember(currentFemale);
        pack.checkAlphaPair();
        assertNotNull(pack.getAlphaPair());

        Werewolf newCurrentMale = pack.getAlphaPair().male();
        pack.removeMember(newCurrentMale);
        pack.checkAlphaPair();
        assertNotNull(pack.getAlphaPair());
    }

    @Test
    void testTryDominateDecreaseRanksDeclareOmegasAndEvolve() {
        Werewolf alphaM = wolf("AlphaM", Gender.MALE, 6, 20, 0.2);
        Werewolf alphaF = wolf("AlphaF", Gender.FEMALE, 5, 18, 0.2);
        Werewolf challenger = wolf("Challenger", Gender.MALE, 5, 30, 0.5);
        Werewolf weak = wolf("Weak", Gender.MALE, 5, 4, 0.1);
        Werewolf adultFemale = wolf("Valkyrie", Gender.FEMALE, 5, 25, 0.5);
        Werewolf pup = wolf("Pup", Gender.MALE, 1, 5, 0.2);
        Werewolf outsider = wolf("Outsider", Gender.MALE, 5, 20, 0.2);

        Pack pack = new Pack(null);
        pack.createHierarchy(List.of(alphaM, alphaF, challenger, weak, adultFemale, pup));

        assertFalse(pack.tryDominate(alphaM, alphaM));
        assertFalse(pack.tryDominate(outsider, alphaM));
        assertFalse(pack.tryDominate(pup, weak));

        Werewolf currentAlphaFemale = pack.getAlphaPair().female();
        assertFalse(pack.tryDominate(challenger, currentAlphaFemale));

        Werewolf currentAlphaMale = pack.getAlphaPair().male();
        assertFalse(pack.tryDominate(adultFemale, currentAlphaMale));

        Werewolf superMale = wolf("SuperMale", Gender.MALE, 7, 120, 0.5);
        pack.addMember(superMale);
        superMale.setRank(Rank.BETA);
        assertTrue(pack.tryDominate(superMale, currentAlphaMale));
        assertEquals(superMale, pack.getAlphaPair().male());

        assertTrue(pack.tryDominate(challenger, weak));

        pack.declareOmegas();
        assertTrue(weak.isOmega());

        assertTrue(pack.tryDominate(superMale, weak));

        Werewolf tank = wolf("Tank", Gender.MALE, 5, 90, 0.0);
        pack.addMember(tank);
        assertFalse(pack.tryDominate(weak, tank));

        Werewolf b1 = wolf("B1", Gender.FEMALE, 5, 20, 0.1);
        Werewolf b2 = wolf("B2", Gender.FEMALE, 5, 19, 0.1);
        pack.addMember(b1);
        pack.addMember(b2);
        b1.setRank(Rank.BETA);
        b2.setRank(Rank.BETA);
        b1.setDominationFactor(-5);
        pack.decreaseRanks();
        assertEquals(Rank.GAMMA, b1.getRank());

        Werewolf g1 = wolf("G1", Gender.FEMALE, 5, 18, 0.1);
        Werewolf g2 = wolf("G2", Gender.FEMALE, 5, 17, 0.1);
        pack.addMember(g1);
        pack.addMember(g2);
        g1.setRank(Rank.GAMMA);
        g2.setRank(Rank.GAMMA);
        g1.setDominationFactor(-4);
        pack.decreaseRanks();
        assertEquals(Rank.DELTA, g1.getRank());

        for (int i = 0; i < 30; i++) {
            pack.evolve();
        }
        assertNotNull(pack.describe());
    }
}