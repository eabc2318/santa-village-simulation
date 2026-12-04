package fr.amu.iut.noel.building;

import fr.amu.iut.noel.character.PostalElf;
import fr.amu.iut.noel.model.Character;

/**
 * Post Office building where postal elves work; forbidden to creatures.
 */
public class PostOffice extends Building {

    /**
     * Constructs a new {@code PostOffice} with the given area and capacity.
     *
     * @param area     the surface area in square meters
     * @param capacity the maximum number of occupants
     */
    public PostOffice(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean canAccept(Character character) {
        return character instanceof PostalElf;
    }
}
