package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Creature;

/**
 * Generic Enclosure building that hosts a single species of {@link Creature}.
 *
 * @param <T> the specific creature species allowed in this enclosure
 */
public class Enclosure<T extends Creature> extends Building {

    private final Class<T> speciesType;
    private final boolean open;

    /**
     * Constructs a new {@code Enclosure} for a specific creature species.
     *
     * @param area        the surface area in square meters
     * @param capacity    the maximum number of creatures
     * @param speciesType the class representing the allowed creature species
     * @param open        {@code true} if the enclosure is open-air, {@code false} if closed
     */
    public Enclosure(double area, int capacity, Class<T> speciesType, boolean open) {
        super(area, capacity);
        this.speciesType = speciesType;
        this.open = open;
    }

    /**
     * Returns the creature species class allowed in this enclosure.
     *
     * @return the species class
     */
    public Class<T> getSpeciesType() {
        return speciesType;
    }

    /**
     * Returns whether this enclosure is open-air.
     *
     * @return {@code true} if open, {@code false} if closed
     */
    public boolean isOpen() {
        return open;
    }

    @Override
    public boolean canAccept(Actor actor) {
        return speciesType.isInstance(actor);
    }
}
