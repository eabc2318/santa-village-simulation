package fr.amu.iut.noel.lycanthrope;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import fr.amu.iut.noel.model.Gender;

/**
 * The alpha pair leading a pack.
 *
 * @param male   the alpha male
 * @param female the alpha female
 */
public record AlphaPair(Werewolf male, Werewolf female) {

    /** Checks that the genders are consistent. */
    public AlphaPair {
        if (male.getGender() != Gender.MALE || female.getGender() != Gender.FEMALE) {
            throw new IllegalArgumentException("an alpha pair needs one male and one female");
        }
    }

    public String describe() {
        return "Alpha pair: " + male.getName() + " ♂ & " + female.getName() + " ♀";
    }

    /**
     * Reproduces: a litter of 1 to 7 young werewolves, limited by the room left.
     *
     * @param levelStrategy strategy assigned to the newborns
     * @param maxPups       maximum number of pups
     * @return the newborns (not yet placed anywhere)
     */
    public List<Werewolf> reproduce(LevelStrategy levelStrategy, int maxPups) {
        List<Werewolf> litter = new ArrayList<>();
        if (maxPups <= 0) {
            return litter;
        }
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        int count = Math.min(rng.nextInt(1, 8), maxPups);
        int averageStrength = (male.getStrength() + female.getStrength()) / 2;
        for (int i = 0; i < count; i++) {
            Gender gender = rng.nextBoolean() ? Gender.MALE : Gender.FEMALE;
            int strength = Math.max(1, averageStrength / 3 + rng.nextInt(-1, 2));
            double impetuosity = rng.nextDouble(0.0, 0.5);
            litter.add(new Werewolf("Pup-" + (i + 1), gender, 0, strength, impetuosity, levelStrategy));
        }
        return litter;
    }
}
