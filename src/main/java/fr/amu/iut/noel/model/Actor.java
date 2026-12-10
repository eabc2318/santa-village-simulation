package fr.amu.iut.noel.model;

import java.util.Random;
import java.util.random.RandomGenerator;

import fr.amu.iut.noel.building.Building;
import fr.amu.iut.noel.building.Confectionery;
import fr.amu.iut.noel.building.StorageReserve;
import fr.amu.iut.noel.building.Workshop;
import fr.amu.iut.noel.exception.BuildingFullException;
import fr.amu.iut.noel.exception.InvalidBuildingAccessException;
import fr.amu.iut.noel.interfaces.Entertainable;
import fr.amu.iut.noel.interfaces.Worker;

/**
 * Base class managing characters in the game, whether they are humanoids or creatures.
 *
 * @author Audren Metery-Drouin
 */
public abstract class Actor {
    private int id;
    private String name;
    private Gender gender;
    private int age;
    private int hunger;
    private int tiredness;
    private int xmasMagic;

    private Building currentBuilding;
    private Building order; // When santa claus gives an order to go to a specific building the next simulation frame

    private static int currentID = 1;

    /** Magic gained when a character performs an activity. */
    public static final int ACTIVITY_MAGIC = 5;
    /** Magic modified when a character witnesses a prank. */
    public static final int PRANK_MAGIC = 1;

    /**
     * Constructor of the {@code Character} class.
     *
     * @param name   the character's name
     * @param gender the character's gender
     * @param age    the character's age
     */
    public Actor(String name, Gender gender, int age) {
        this.id = currentID;
        currentID++;

        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hunger = 0;
        this.tiredness = 0;
        this.xmasMagic = 0;
    }

    /**
     * Emits a sound.
     */
    public void emitSound() {
        System.out.println("<Beep> im an actor and I did not define my sound method <bip>");
    }

    /**
     * Gives an order to move to a specific building next frame
     */
    public void giveOrder(Building building) {
        if (building != null) {
            order = building;
        }
    }

    /**
     * Moves the character inside or outside a building.
     */
    public void move(Building building) {
        if (order != null && building != null) { // We only follow the order if we are trying to enter a building (not exit)
            // Leave current building
            if (currentBuilding != order && currentBuilding != null) {
                if (currentBuilding.getOccupants().contains(this)) {
                    currentBuilding.removeOccupant(this);
                }
                currentBuilding = null;
            }
            // Follow santa claus order
            if (order.canAccept(this) && order.getCapacity()-order.getOccupantCount() > 0) {
                // Enter building
                Building tmp = order;
                order = null; // Remove order
                move(tmp);
                System.out.println("Successfully followed the order to move into a specific building");
            } else {
                // Leave current building
                if (currentBuilding != null && currentBuilding != order) {
                    if (currentBuilding.getOccupants().contains(this)) {
                        currentBuilding.removeOccupant(this);
                    }
                    currentBuilding = null;
                }
                System.out.println("The actor #" + getId() + " which received your order couldn't enter the chosen building, the actor stays in front of the building..");
            }
        } else if (building != null) {
            if (currentBuilding != building && currentBuilding != null) {
                // Different buildings, leave the previous one
                if (currentBuilding.getOccupants().contains(this)) {
                    currentBuilding.removeOccupant(this);
                }
            }
            // Enter new building
            currentBuilding = building;
            try {
                currentBuilding.addOccupant(this);
            } catch (BuildingFullException exception) {
                System.err.println("The building is full, cannot enter");
            } catch(InvalidBuildingAccessException exception) {
                System.err.println("Permission not granted to enter this building");
            }
        } else if (currentBuilding != null) {
            // Leave current building
            if (currentBuilding.getOccupants().contains(this)) {
                currentBuilding.removeOccupant(this);
            }
            currentBuilding = null;
        }
    }

    /**
     * Restores the character's energy.
     */
    public void restore(Food eatingFood) {
        // Eat food
        if (eatingFood != null) {
            this.eat(eatingFood);
        }
        // Slightly get less tired
        setTiredness(getTiredness()-1);
    }

    /**
     * Creates a child character of the same type as the parent.
     *
     * @param name   the child's name
     * @param gender the child's gender
     * @return the newly created child
     */
    public Actor createChild(String name, Gender gender) {
        try {
            return this.getClass().getConstructor(String.class, Gender.class, int.class).newInstance(name, gender, 0);
        } catch (Exception e) {
            throw new RuntimeException("Error while creating child", e);
        }
    }

    /**
     * Performs a given activity.
     *
     * @param activity the activity to perform
     */
    public void doActivity(Activity activity, SantaVillage village) {
        switch (activity) {
            case PLAY:
                // Entertain if possible
                if (this instanceof Entertainable) {
                    ((Entertainable) this).entertain();
                }
                break;
            case WORK:
                // Work if possible
                if (this instanceof Worker) {
                    this.work(village);
                }
                break;
            case SLEEP:
                // Sleep (reset tiredness to 0)
                this.setTiredness(this.getTiredness()-5);
                break;
            default:
                break;
        }
    }

    private static Random generator = Random.from(RandomGenerator.getDefault());
    private static int getRandomInt(int min, int max) {
        return generator.nextInt(min, max);
    }

    public void work(SantaVillage village) {
        System.out.println(this.getName() + " (#" + this.getId() + ") is working...");
        if (this.getCurrentBuilding() instanceof Confectionery || this.getCurrentBuilding() instanceof Workshop) {
            // Working in the confectionery or workshop to produce food
            FoodType producedRandomFoodType = FoodType.values()[getRandomInt(0, FoodType.values().length)];
            // Get a storage from the village with some empty space left
            StorageReserve storage = null;
            for (Building building : village.getBuildings()) {
                if (building instanceof StorageReserve) {
                    if (storage == null) {
                        // No current storage so we can only choose this one
                        storage = (StorageReserve) building;
                    } else if (((StorageReserve) building).getQuantity(producedRandomFoodType) < storage.getQuantity(producedRandomFoodType)) {
                        // This reserve has less of this food type so we store there
                        storage = (StorageReserve) building;
                    }
                }
            }
            if (storage != null) {
                storage.addFood(producedRandomFoodType, 2);
            }
        }
    }

    /**
     * Modifies the character's Christmas magic, clamping it to a minimum of 0.
     *
     * @param amount the amount to add (or subtract if negative)
     */
    public void modifyXmasMagic(int amount) {
        xmasMagic += amount;
        if (xmasMagic < 0) {
            xmasMagic = 0;
        }
    }

    /**
     * Feeds the character with the given food item, reducing hunger down to a minimum of 0.
     *
     * @param food the food item to eat
     */
    public void eat(Food food) {
        System.out.println(this.getName() + " (#" + this.getId() + ") is eating...");
        hunger -= food.getNutritionValue();
        if (hunger < 0) {
            hunger = 0;
        }
    }

    /**
     * Reacts to witnessing a prank.
     *
     * @param prank the prank witnessed
     */
    public abstract void witnessPrank(Prank prank);

    /**
     * Returns the character's current building.
     *
     * @return the building
     */
    public Building getCurrentBuilding() {
        return currentBuilding;
    }

    /**
     * Returns the character's id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the character's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the character's gender.
     *
     * @return the gender
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Returns the character's age.
     *
     * @return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns the character's hunger level.
     *
     * @return the hunger level
     */
    public int getHunger() {
        return hunger;
    }

    /**
     * Returns the character's tiredness level.
     *
     * @return the tiredness level
     */
    public int getTiredness() {
        return tiredness;
    }

    /**
     * Returns the character's Christmas magic level.
     *
     * @return the Christmas magic level
     */
    public int getXmasMagic() {
        return xmasMagic;
    }

    /**
     * Sets the character's name.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the character's gender.
     *
     * @param gender the new gender
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Sets the character's age.
     *
     * @param age the new age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Sets the character's hunger level.
     *
     * @param hunger the new hunger level
     */
    public void setHunger(int hunger) {
        this.hunger = hunger;
        if (this.hunger < 0) {
            this.hunger = 0;
        }
    }

    /**
     * Sets the character's tiredness level.
     *
     * @param tiredness the new tiredness level
     */
    public void setTiredness(int tiredness) {
        this.tiredness = tiredness;
        if (this.tiredness < 0) {
            this.tiredness = 0;
        }
    }

    /**
     * Sets the character's Christmas magic level.
     *
     * @param xmasMagic the new Christmas magic level
     */
    public void setXmasMagic(int xmasMagic) {
        this.xmasMagic = xmasMagic;
        if (this.xmasMagic < 0) {
            this.xmasMagic = 0;
        }
    }

    @Override
    public String toString() {
        return "Actor[id=" + id + ",name=" + name + ",gender=" + gender.toString() + ",age=" + age + ",hunger=" + hunger + ",tiredness=" + tiredness + ",xmasMagic=" + xmasMagic + "] (" + getClass().getSimpleName() + ")";
    }
}