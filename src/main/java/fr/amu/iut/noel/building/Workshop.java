package fr.amu.iut.noel.building;

import fr.amu.iut.noel.character.ChristmasFairy;
import fr.amu.iut.noel.character.Imp;
import fr.amu.iut.noel.model.Character;

/**
 * Workshop building where imps and Christmas fairies work; forbidden to creatures.
 */
public class Workshop extends Building {

    /**
     * Constructs a new {@code Workshop} with the given area and capacity.
     *
     * @param area     the surface area in square meters
     * @param capacity the maximum number of occupants
     */
    public Workshop(double area, int capacity) {
        super(area, capacity);
    }

    @Override
    public boolean canAccept(Character character) {
        return character instanceof Imp || character instanceof ChristmasFairy;
    }
}
