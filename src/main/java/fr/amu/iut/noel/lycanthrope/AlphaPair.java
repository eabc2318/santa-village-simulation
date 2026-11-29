package fr.amu.iut.noel.lycanthrope;

import java.util.ArrayList;
import java.util.List;
import fr.amu.iut.noel.creatures.Lycanthrope;
import fr.amu.iut.noel.model.Gender;

/**
 * The alpha pair leading a pack.
 *
 * @param male the alpha male
 * @param female the alpha female
 */
public record AlphaPair(Lycanthrope male, Lycanthrope female) implements Displayable {

    /** Checks that the genders are consistent. */
    public AlphaPair {
        if (male.getGender() != Gender.MALE || female.getGender() != Gender.FEMALE) {
            throw new IllegalArgumentException("an alpha pair needs one male and one female");
        }
    }

    @Override
    public String describe() {
        return "Alpha pair: " + male.getName() + " ♂ & " + female.getName() + " ♀";
    }

    /**
     * Reproduces: a litter of 1 to 7 young lycanthropes, limited by the room left.
     *
     * @param factory creates the newborns
     * @param maxPups maximum number of pups
     * @return the newborns (not yet placed anywhere)
     */
    public List<Lycanthrope> reproduce(CharacterFactory factory, int maxPups) {
        List<Lycanthrope> litter = new ArrayList<>();
        int count = Math.min(factory.random().nextInt(1, 7), maxPups);
        int averageStrength = (male.getStrength() + female.getStrength()) / 2;
        for (int i = 0; i < count; i++) {
            Gender gender = factory.random().chance(0.5) ? Gender.MALE : Gender.FEMALE;
            int strength = Math.max(1, averageStrength / 3 + factory.random().nextInt(-1, 1));
            litter.add(factory.newLycanthropePup(gender, strength));
        }
        return litter;
    }
}
