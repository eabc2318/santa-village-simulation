package fr.amu.iut.noel.building;

import fr.amu.iut.noel.model.Character;

/**
 * Singleton representing the Clock Tower, a unique building without occupants
 * that tracks the village's total Christmas magic and the current hour.
 */
public final class ClockTower extends Building {

    private static ClockTower instance;

    private int totalChristmasMagic;
    private int currentHour;

    private ClockTower() {
        super(40.0, 0);
        this.totalChristmasMagic = 0;
        this.currentHour = 0;
    }

    /**
     * Returns the unique {@code ClockTower} instance.
     *
     * @return the singleton instance of the Clock Tower
     */
    public static synchronized ClockTower getInstance() {
        if (instance == null) {
            instance = new ClockTower();
        }
        return instance;
    }

    @Override
    public boolean canAccept(Character character) {
        return false;
    }

    /**
     * Returns the total Christmas magic accumulated in the village.
     *
     * @return the total Christmas magic
     */
    public int getTotalChristmasMagic() {
        return totalChristmasMagic;
    }

    /**
     * Sets the total Christmas magic of the village (clamped at 0).
     *
     * @param totalChristmasMagic the new total Christmas magic
     */
    public void setTotalChristmasMagic(int totalChristmasMagic) {
        this.totalChristmasMagic = Math.max(0, totalChristmasMagic);
    }

    /**
     * Adds (or subtracts if negative) Christmas magic to the village total, clamped at 0.
     *
     * @param delta the amount of magic to add
     */
    public void addChristmasMagic(int delta) {
        this.totalChristmasMagic = Math.max(0, this.totalChristmasMagic + delta);
    }

    /**
     * Returns the current hour of the day (0 to 23).
     *
     * @return the current hour
     */
    public int getCurrentHour() {
        return currentHour;
    }

    /**
     * Advances the clock by one hour, wrapping around at 24.
     */
    public void advanceHour() {
        this.currentHour = (this.currentHour + 1) % 24;
    }
}
