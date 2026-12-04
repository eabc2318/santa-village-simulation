package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Character;

/**
 * Magic School building where characters can freely behave as fantastic beings.
 */
public class MagicSchool extends Building {

    /**
     * Constructs a new {@code MagicSchool} with the given area and capacity.
     *
     * @param area     the surface area in square meters
     * @param capacity the maximum number of occupants
     */
    public MagicSchool(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean canAccept(Character character) {
        return character != null;
    }
}
