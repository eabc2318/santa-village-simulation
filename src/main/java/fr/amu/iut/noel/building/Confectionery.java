package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Character;

/**
 * Confectionery building where all characters can eat and restore their hunger.
 */
public class Confectionery extends Building {

    /**
     * Constructs a new {@code Confectionery} with the given area and capacity.
     *
     * @param area     the surface area in square meters
     * @param capacity the maximum number of occupants
     */
    public Confectionery(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean canAccept(Character character) {
        return character != null;
    }
}
