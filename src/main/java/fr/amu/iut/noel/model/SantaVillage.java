package fr.amu.iut.noel.model;

import fr.amu.iut.noel.building.Building;
import fr.amu.iut.noel.exception.VillageException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents Santa's Village, holding all buildings, global limits, and Santa Claus.
 */
public class SantaVillage {

    private final SantaClaus santaClaus;
    private final double maxArea;
    private final int maxCapacity;
    private final List<Building> buildings;

    /**
     * Constructs a new {@code SantaVillage} with the given area and capacity limits.
     *
     * @param maxArea     the maximum total surface area of buildings in square meters
     * @param maxCapacity the maximum total character capacity of the village
     */
    public SantaVillage(double maxArea, int maxCapacity) {
        this.santaClaus = SantaClaus.getInstance();
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.buildings = new ArrayList<>();
    }

    /**
     * Adds a building to the village if it does not exceed the village's area or capacity limits.
     *
     * @param building the building to add
     * @throws VillageException if adding the building exceeds {@code maxArea} or {@code maxCapacity}
     */
    public void addBuilding(Building building) throws VillageException {
        double currentArea = 0;
        int currentCapacity = 0;
        for (Building b : buildings) {
            currentArea += b.getArea();
            currentCapacity += b.getCapacity();
        }
        if (currentArea + building.getArea() > maxArea) {
            throw new VillageException("Cannot add building: maximum village area exceeded.");
        }
        if (currentCapacity + building.getCapacity() > maxCapacity) {
            throw new VillageException("Cannot add building: maximum village capacity exceeded.");
        }
        buildings.add(building);
    }

    /**
     * Returns the total number of characters currently present across all buildings.
     *
     * @return the total occupant count
     */
    public int getTotalOccupants() {
        int total = 0;
        for (Building b : buildings) {
            total += b.getOccupantCount();
        }
        return total;
    }

    /**
     * Returns an unmodifiable view of the buildings in the village.
     *
     * @return the list of buildings
     */
    public List<Building> getBuildings() {
        return Collections.unmodifiableList(buildings);
    }

    /**
     * Returns the {@code SantaClaus} singleton instance.
     *
     * @return Santa Claus
     */
    public SantaClaus getSantaClaus() {
        return santaClaus;
    }

    /**
     * Returns the maximum surface area of the village.
     *
     * @return the maximum area in square meters
     */
    public double getMaxArea() {
        return maxArea;
    }

    /**
     * Returns the maximum character capacity of the village.
     *
     * @return the maximum capacity
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }
}
