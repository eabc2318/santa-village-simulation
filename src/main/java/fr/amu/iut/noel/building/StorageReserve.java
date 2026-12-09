package fr.amu.iut.noel.building;

import fr.amu.iut.noel.exception.InsufficientFoodException;
import fr.amu.iut.noel.model.Actor;
import fr.amu.iut.noel.model.FoodType;

import java.util.EnumMap;
import java.util.Map;

/**
 * Storage Reserve building that cannot host occupants and stores limited quantities of food.
 */
public class StorageReserve extends Building {

    private final int maxQuantityPerFood;
    private final Map<FoodType, Integer> stock;
    private int totalFoodCount;

    /**
     * Constructs a new {@code StorageReserve} with the given area and per-food capacity.
     *
     * @param area               the surface area in square meters
     * @param maxQuantityPerFood the maximum quantity that can be stored for each food type
     */
    public StorageReserve(double area, int maxQuantityPerFood) {
        super(area, 0);
        this.maxQuantityPerFood = maxQuantityPerFood;
        this.stock = new EnumMap<>(FoodType.class);
        this.totalFoodCount = 0;
        for (FoodType type : FoodType.values()) {
            stock.put(type, 0);
        }
    }

    @Override
    public boolean canAccept(Actor actor) {
        return false;
    }

    /**
     * Adds food to the reserve, clamped to {@code maxQuantityPerFood}.
     *
     * @param foodType the type of food to add
     * @param quantity the quantity to add (must be positive)
     */
    public void addFood(FoodType foodType, int quantity) {
        if (quantity <= 0) {
            return;
        }
        int current = stock.getOrDefault(foodType, 0);
        int updated = Math.min(maxQuantityPerFood, current + quantity);
        stock.put(foodType, updated);
        totalFoodCount += (updated - current);
    }

    /**
     * Removes food from the reserve if enough stock is available.
     *
     * @param foodType the type of food to take
     * @param quantity the quantity to take
     * @throws InsufficientFoodException if the requested quantity exceeds available stock
     */
    public void takeFood(FoodType foodType, int quantity) throws InsufficientFoodException {
        if (quantity <= 0) {
            return;
        }
        int current = stock.getOrDefault(foodType, 0);
        if (quantity > current) {
            throw new InsufficientFoodException(
                    "Not enough " + foodType + " in reserve (requested " + quantity + ", available " + current + ").");
        }
        stock.put(foodType, current - quantity);
        totalFoodCount -= quantity;
    }

    /**
     * Returns the current quantity stored for the given food type.
     *
     * @param foodType the type of food
     * @return the available quantity
     */
    public int getQuantity(FoodType foodType) {
        return stock.getOrDefault(foodType, 0);
    }

    /**
     * Returns the total number of food items currently stored in this reserve.
     *
     * @return the total food count
     */
    public int getTotalFoodCount() {
        return totalFoodCount;
    }

    /**
     * Returns the maximum quantity allowed per food type.
     *
     * @return the maximum quantity per food type
     */
    public int getMaxQuantityPerFood() {
        return maxQuantityPerFood;
    }
}
