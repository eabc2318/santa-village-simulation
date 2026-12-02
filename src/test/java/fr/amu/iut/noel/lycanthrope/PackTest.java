package fr.amu.iut.noel.lycanthrope;

import java.util.List;
import fr.amu.iut.noel.exception.NoAlphaPairException;
import fr.amu.iut.noel.model.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PackTest {

    @Test
    void testPackHierarchyAndReproduction() throws NoAlphaPairException {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf male = new Werewolf("Renji", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf female = new Werewolf("Rukia", Gender.FEMALE, 5, 18, 0.1, strategy);

        Pack pack = new Pack(null, strategy);
        pack.createHierarchy(List.of(male, female));

        assertEquals(2, pack.getMembers().size());
        assertNotNull(pack.getAlphaPair());

        List<Werewolf> pups = pack.reproduce();
        assertFalseEmptyOrPositive(pups.size());
        assertTrue(pack.hasGivenBirth());
    }

    @Test
    void testReproduceWithoutAlphaPair() {
        Pack pack = new Pack(null);
        assertThrows(NoAlphaPairException.class, pack::reproduce);
    }

    private void assertFalseEmptyOrPositive(int size) {
        assertTrue(size >= 1 && size <= 7);
    }

    @Test
    void testBuildingGetter() {
        Pack packWithNullBuilding = new Pack(null);
        assertNull(packWithNullBuilding.getBuilding());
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
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 5, 15, 0.2, strategy);
        Pack pack = new Pack(null, strategy);

        assertTrue(pack.getMembers().isEmpty());

        pack.addMember(wolf);
        assertEquals(1, pack.getMembers().size());
        assertEquals(pack, wolf.getPack());

        pack.removeMember(wolf);
        assertTrue(pack.getMembers().isEmpty());
        assertNull(wolf.getPack());
    }

    @Test
    void testAlphaPairGetterAfterHierarchy() {
        LevelStrategy strategy = new DefaultLevelStrategy();
        Werewolf male = new Werewolf("Fenrir", Gender.MALE, 6, 20, 0.2, strategy);
        Werewolf female = new Werewolf("Skoll", Gender.FEMALE, 5, 18, 0.1, strategy);
        Pack pack = new Pack(null, strategy);

        assertNull(pack.getAlphaPair());

        pack.createHierarchy(List.of(male, female));
        assertNotNull(pack.getAlphaPair());
        assertEquals(male, pack.getAlphaPair().male());
        assertEquals(female, pack.getAlphaPair().female());
    }
}