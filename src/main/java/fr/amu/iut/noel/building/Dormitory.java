package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Gender;
import fr.amu.iut.noel.model.Humanoid;

/**
 * Non-mixed Dormitory building where humanoids of a single gender can rest.
 */
public class Dormitory extends Building {

    private final Gender allowedGender;

    /**
     * Constructs a new {@code Dormitory} with the given area, capacity, and allowed gender.
     *
     * @param area          the surface area in square meters
     * @param capacity      the maximum number of occupants
     * @param allowedGender the only gender allowed in this dormitory
     */
    public Dormitory(double area, int capacity, Gender allowedGender) {
        super(area, capacity);
        this.allowedGender = allowedGender;
    }

    /**
     * Returns the gender allowed to enter this dormitory.
     *
     * @return the allowed gender
     */
    public Gender getAllowedGender() {
        return allowedGender;
    }

    @Override
    public boolean canAccept(Actor actor) {
        return actor instanceof Humanoid && actor.getGender() == allowedGender;
    }
}
