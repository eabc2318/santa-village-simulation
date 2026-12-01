package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Character;

/**
 * Singleton representing Santa's House, a unique building that cannot host any occupants.
 */
public final class SantaHouse extends Building {

    private static SantaHouse instance;

    private SantaHouse() {
        super(120.0, 0);
    }

    /**
     * Returns the unique {@code SantaHouse} instance.
     *
     * @return the singleton instance of Santa's House
     */
    public static synchronized SantaHouse getInstance() {
        if (instance == null) {
            instance = new SantaHouse();
        }
        return instance;
    }

    @Override
    public boolean canAccept(Character character) {
        return false;
    }
}
