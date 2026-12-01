package fr.amu.iut.noel.model;

import fr.amu.iut.noel.building.Building;
import fr.amu.iut.noel.exception.ActionLimitExceededException;
import fr.amu.iut.noel.exception.BuildingFullException;
import fr.amu.iut.noel.exception.BuildingNotCleanableException;
import fr.amu.iut.noel.exception.InvalidBuildingAccessException;

/**
 * Singleton representing Santa Claus, controlled by the player with a limited number of actions per turn.
 */
public final class SantaClaus {

    /** Default maximum number of actions Santa Claus can perform per turn. */
    public static final int DEFAULT_MAX_ACTIONS = 3;

    private static SantaClaus instance;

    private int maxActionsPerTurn;
    private int remainingActions;

    private SantaClaus() {
        this.maxActionsPerTurn = DEFAULT_MAX_ACTIONS;
        this.remainingActions = DEFAULT_MAX_ACTIONS;
    }

    /**
     * Returns the unique {@code SantaClaus} instance.
     *
     * @return the singleton instance of Santa Claus
     */
    public static synchronized SantaClaus getInstance() {
        if (instance == null) {
            instance = new SantaClaus();
        }
        return instance;
    }

    private void consumeAction() throws ActionLimitExceededException {
        if (remainingActions <= 0) {
            throw new ActionLimitExceededException("No remaining actions for this turn.");
        }
        remainingActions--;
    }

    /**
     * Resets the remaining actions to the maximum allowed per turn.
     */
    public void resetTurnActions() {
        this.remainingActions = this.maxActionsPerTurn;
    }

    /**
     * Returns the number of actions remaining in the current turn.
     *
     * @return the remaining action count
     */
    public int getRemainingActions() {
        return remainingActions;
    }

    /**
     * Sets the maximum number of actions allowed per turn.
     *
     * @param maxActionsPerTurn the new maximum (must be positive)
     */
    public void setMaxActionsPerTurn(int maxActionsPerTurn) {
        if (maxActionsPerTurn > 0) {
            this.maxActionsPerTurn = maxActionsPerTurn;
        }
    }

    /**
     * Inspects a building and returns a summary of its state and occupants.
     *
     * @param building the building to inspect
     * @return a formatted summary string
     * @throws ActionLimitExceededException if Santa Claus has no actions left this turn
     */
    public String inspectBuilding(Building building) throws ActionLimitExceededException {
        consumeAction();
        return building.getClass().getSimpleName()
                + " [cleanliness=" + building.getCleanliness()
                + ", occupants=" + building.getOccupantCount()
                + "/" + building.getCapacity() + "]";
    }

    /**
     * Requests cleaning of a dirty and empty building.
     *
     * @param building the building to clean
     * @throws ActionLimitExceededException  if Santa Claus has no actions left this turn
     * @throws BuildingNotCleanableException if the building is not dirty or not empty
     */
    public void requestCleaning(Building building)
            throws ActionLimitExceededException, BuildingNotCleanableException {
        consumeAction();
        building.clean();
    }

    /**
     * Transfers a character from one building to another.
     *
     * @param character the character to transfer
     * @param from      the source building
     * @param to        the destination building
     * @throws ActionLimitExceededException   if Santa Claus has no actions left this turn
     * @throws BuildingFullException          if the destination building is full
     * @throws InvalidBuildingAccessException if the character is not allowed in the destination building
     */
    public void transferCharacter(Character character, Building from, Building to)
            throws ActionLimitExceededException, BuildingFullException, InvalidBuildingAccessException {
        consumeAction();
        from.removeOccupant(character);
        try {
            to.addOccupant(character);
        } catch (BuildingFullException | InvalidBuildingAccessException e) {
            // Rollback if the destination rejects the character
            try {
                from.addOccupant(character);
            } catch (BuildingFullException | InvalidBuildingAccessException ignored) {
                // Source already hosted this character
            }
            throw e;
        }
    }
}
