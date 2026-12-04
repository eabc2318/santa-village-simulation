package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Character;
import fr.amu.iut.noel.model.Creature;

/**
 * Toy Shop building for entertainment, forbidden to creatures.
 */
public class ToyShop extends Building {

    /**
     * Constructs a new {@code ToyShop} with the given area and capacity.
     *
     * @param area     the surface area in square meters
     * @param capacity the maximum number of occupants
     */
    public ToyShop(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean canAccept(Character character) {
        return character != null && !(character instanceof Creature);
    }
}
