package fr.amu.iut.noel.interfaces;

import fr.amu.iut.noel.model.SantaVillage;

/**
 * Represents an entity that can work in Santa's Village.
 *
 * @author Audren Metery-Drouin
 */
public interface Worker {
    /**
     * Performs work in the village.
     */
    void work(SantaVillage village);
}
