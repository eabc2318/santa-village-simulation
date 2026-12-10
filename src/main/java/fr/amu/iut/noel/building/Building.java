package fr.amu.iut.noel.building;

import fr.amu.iut.noel.exception.BuildingFullException;
import fr.amu.iut.noel.exception.BuildingNotCleanableException;
import fr.amu.iut.noel.exception.InvalidBuildingAccessException;
import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.Cleanliness;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class for all buildings in Santa's Village.
 * Manages surface area, maximum capacity, cleanliness state, and occupants.
 */
public abstract class Building {

    private static int nextId = 1;

    private final int id;
    private final double area;
    private final int capacity;
    private Cleanliness cleanliness;
    private final List<Actor> occupants;

    /**
     * Constructs a new {@code Building} with the specified area and capacity.
     *
     * @param area     the surface area in square meters
     * @param capacity the maximum number of characters the building can hold
     */
    protected Building(double area, int capacity) {
        this.id = nextId++;
        this.area = area;
        this.capacity = capacity;
        this.cleanliness = Cleanliness.GOOD;
        this.occupants = new ArrayList<>();
    }

    /**
     * Checks whether the given character is allowed to enter this building.
     *
     * @param character the character attempting to enter
     * @return {@code true} if the character is allowed, {@code false} otherwise
     */
    public abstract boolean canAccept(Actor character);

    /**
     * Adds a character to this building if capacity and access rules allow it.
     *
     * @param character the character to add
     * @throws BuildingFullException          if the building has reached its maximum capacity
     * @throws InvalidBuildingAccessException if the character is not allowed in this building
     */
    public void addOccupant(Actor character)
            throws BuildingFullException, InvalidBuildingAccessException {
        if (!canAccept(character)) {
            throw new InvalidBuildingAccessException(
                    "Character is not allowed to enter " + getClass().getSimpleName() + ".");
        }
        if (occupants.size() >= capacity) {
            throw new BuildingFullException(
                    getClass().getSimpleName() + " has reached its maximum capacity of " + capacity + ".");
        }
        occupants.add(character);
    }

    /**
     * Removes a character from this building.
     *
     * @param character the character to remove
     * @return {@code true} if the character was present and removed, {@code false} otherwise
     */
    public boolean removeOccupant(Actor character) {
        return occupants.remove(character);
    }

    /**
     * Cleans the building if it is both dirty and empty.
     *
     * @throws BuildingNotCleanableException if the building is not dirty or still has occupants
     */
    public void clean() throws BuildingNotCleanableException {
        if (!cleanliness.isDirty() || !occupants.isEmpty()) {
            throw new BuildingNotCleanableException(
                    getClass().getSimpleName() + " can only be cleaned when dirty and empty.");
        }
        this.cleanliness = Cleanliness.GOOD;
    }

    /**
     * Returns the surface area of the building.
     *
     * @return the area in square meters
     */
    public double getArea() {
        return area;
    }

    /**
     * Returns the maximum occupant capacity of the building.
     *
     * @return the maximum capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the current cleanliness level of the building.
     *
     * @return the cleanliness level
     */
    public Cleanliness getCleanliness() {
        return cleanliness;
    }

    /**
     * Updates the cleanliness level of the building.
     *
     * @param cleanliness the new cleanliness level
     */
    public void setCleanliness(Cleanliness cleanliness) {
        this.cleanliness = cleanliness;
    }

    /**
     * Returns the current number of occupants in the building.
     *
     * @return the occupant count
     */
    public int getOccupantCount() {
        return occupants.size();
    }

    /**
     * Returns the unique identifier of this building.
     *
     * @return the building ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns an unmodifiable view of the characters currently in the building.
     *
     * @return the list of occupants
     */
    public List<Actor> getOccupants() {
        return Collections.unmodifiableList(occupants);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " #" + id
                + " [area=" + area
                + ", occupants=" + occupants.size() + "/" + capacity
                + ", cleanliness=" + cleanliness + "]";
    }
}
