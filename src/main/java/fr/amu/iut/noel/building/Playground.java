package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Character;

/**
 * Open-air Playground where characters can entertain themselves and behave as fantastic beings.
 */
public class Playground extends Building {

    /**
     * Constructs a new {@code Playground} with the given area and capacity.
     *
     * @param area     the surface area in square meters
     * @param capacity the maximum number of occupants
     */
    public Playground(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean canAccept(Character character) {
        return character != null;
    }
}
