package fr.amu.iut.noel.simulation;

import fr.amu.iut.noel.model.*;
import fr.amu.iut.noel.character.*;
import fr.amu.iut.noel.creatures.*;
import fr.amu.iut.noel.exception.InsufficientFoodException;
import fr.amu.iut.noel.exception.VillageException;
import fr.amu.iut.noel.building.*;
import fr.amu.iut.noel.lycanthrope.DefaultLevelStrategy;
import fr.amu.iut.noel.lycanthrope.LevelStrategy;
import fr.amu.iut.noel.lycanthrope.Werewolf;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;  // Import the Scanner class
import java.util.random.RandomGenerator;

public class Simulation {
    private static int hour = 1; // 0 -> 0 a.m., 1 -> 6 a.m., 2 -> 12 a.m., 3 -> 6 p.m.
    private static int day = 27;
    private static int month = 11;

    // private SantaClaus santa = new SantaClaus();
    // private Building[] buildings = ;
    private static List<Actor> actors = new ArrayList<>();
    private static final SantaVillage village = new SantaVillage(3000.0, 250);

    private static Random generator = Random.from(RandomGenerator.getDefault());

    private static Scanner terminalScanner = new Scanner(System.in);  // Create a Scanner object (terminal input)

    private static final int soundEmission_percentChance = 5;
    private static final int impTransformation_percentChance = 20;
    
    private static boolean simulationEnded = false;

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    /**
     * Allows to randomly get a number between a min and max value
     */
    private static int getRandomInt(int min, int max) {
        return generator.nextInt(min, max);
    }

    /**
     * Actors emit random sounds
     */
    private static void emitRandomActorSounds() {
        for (Actor actor : actors) {
            if (generator.nextInt(100) < soundEmission_percentChance) {
                actor.emitSound();
            }
        }
    }

    /**
     * Imp randomly turn into prankster imp to make pranks
     */
    private static void impRandomlyTransformate() {
        for (Actor actor : actors) {
            if (actor instanceof PranksterImp) {
                if (generator.nextInt(100) < impTransformation_percentChance) {
                    // Transform into a prankster imp
                    PranksterImp pranksterImp = (PranksterImp) actor;
                    pranksterImp.setPrankster(true);
                    System.out.println("-> Imp (#" + actor.getId() + ") transformed into a prankster imp!");

                    // Do a prank
                    Prank chosenPrank = Prank.values()[getRandomInt(0, Prank.values().length)];
                    System.out.println("Imp (#" + actor.getId() + ") did the prank: "+ chosenPrank.toString() +"!");

                    Building currentBuilding = actor.getCurrentBuilding();
                    if (currentBuilding != null) {
                        for (Actor actorInBuilding : currentBuilding.getOccupants()) {
                            if (actorInBuilding != actor) {
                                System.out.println(actorInBuilding.getName() + " (#" + actorInBuilding.getId() + ") saw the prank..");
                                actorInBuilding.witnessPrank(chosenPrank);
                            }
                        }
                    }

                    // Transform back into an imp
                    pranksterImp.setPrankster(false);
                }
            }
        }
    }

    /**
     * Allows to choose a random name
     */
    private static String getRandomName() {
        String[] possibleNames = {
             "Abou", "Aki", "Alice",
             "Bob", "Bernard", "Betty",
             "Christina", "Chloé", "Clément", "Cassandre",
             "Démétri", "Dulvin",
             "Eric", "Edward",
             "George",
             "Henry", "Harold", "Homer",
             "Kalt",
             "Lord", "Lucie", "Lucas",
             "Morty", "Mal-aimé",
             "Olivier",
             "Patrick",
             "Quentin",
             "Russolini",
             "Sebastien",
             "Tortue Ninja",
             "Victor",
        };

        return possibleNames[getRandomInt(0, possibleNames.length)];
    }

     /**
     * Allows to choose a random gender
     */
    private static Gender getRandomGender() {
        return Gender.values()[getRandomInt(0, Gender.values().length)];
    }

    /**
     * Allows to display all the actors currently in the simulation
     */
    public static void displayActors() {
        System.out.println("Acteurs actuelles dans la simulation:");
        for (Actor actor : actors) {
            System.out.println("\t" + ANSI_RED + actor + ANSI_RESET);
        }
    }
    public static void displayActors(Building building) {
        System.out.println("Acteurs actuelles dans ce bâtiment:");
        for (Actor actor : building.getOccupants()) {
            System.out.println("\t" + ANSI_RED + actor + ANSI_RESET);
        }
    }

    /**
     * Allows to get an actor in the simulation from it's ID
     */
    public static Actor getActorFromID(int id) {
        Actor foundActor = null;
        for (Actor actor : actors) {
            if (actor.getId() == id) {
                foundActor = actor;
                break;
            }
        }
        return foundActor;
    }
    /**
     * Allows to get an actor in the simulation from it's ID
     */
    public static Building getBuildingFromID(int id) {
        Building foundBuilding = null;
        for (Building building : village.getBuildings()) {
            if (building.getId() == id) {
                foundBuilding = building;
                break;
            }
        }
        return foundBuilding;
    }

    /**
     * Allows to initialize every building of the village in the simulation
     */
    public static void initBuildings() {
        try {
            // Batîments uniques
            village.addBuilding(SantaHouse.getInstance()); // Only one Santa House
            village.addBuilding(ClockTower.getInstance()); // Only one ClockTower

            // StorageReserve
            for (int i=0; i < 2; i = i+1) { // 2 StorageReserve
                int area = getRandomInt(30, 50);
                int capacity = getRandomInt(5, 8);
                village.addBuilding(new StorageReserve(area, capacity));
            }

            // Dormitory
            for (int i=0; i < 3; i = i+1) { // 2 Dormitory
                int area = getRandomInt(50, 100);
                int capacity = getRandomInt(6, 10);
                village.addBuilding(new Dormitory(area, capacity, Gender.MALE));
                village.addBuilding(new Dormitory(area, capacity, Gender.FEMALE));
            }

            // Enclosure
            List<Class<? extends Creature>> creatureTypes = List.of(LivingSnowman.class, Werewolf.class, NorthSpirit.class, Reindeer.class);
            for (Class<? extends Creature> creatureType : creatureTypes) { // One enclosure per creature
                int area = getRandomInt(30, 50);
                int capacity = getRandomInt(6, 10);
                village.addBuilding(new Enclosure<>(area, capacity, creatureType, true));
            }

            // Confectionery
            for (int i=0; i < 4; i = i+1) { // 4 Confectionery
                int area = getRandomInt(50, 100);
                int capacity = getRandomInt(8, 10);
                village.addBuilding(new Confectionery(area, capacity));
            }

            // Workshop
            for (int i=0; i < 3; i = i+1) { // 3 Workshop
                int area = getRandomInt(60, 150);
                int capacity = getRandomInt(10, 14);
                village.addBuilding(new Workshop(area, capacity));
            }

            // Post Office
            for (int i=0; i < 4; i = i+1) { // 4 PostOffice
                int area = getRandomInt(30, 60);
                int capacity = getRandomInt(4, 7);
                village.addBuilding(new PostOffice(area, capacity));
            }

            // Magic School
            for (int i=0; i < 3; i = i+1) { // 3 MagicSchool
                int area = getRandomInt(60, 120);
                int capacity = getRandomInt(10, 30);
                village.addBuilding(new MagicSchool(area, capacity));
            }

            // Toy Shop
            for (int i=0; i < 2; i = i+1) { // 2 ToyShop
                int area = getRandomInt(30, 60);
                int capacity = getRandomInt(5, 8);
                village.addBuilding(new ToyShop(area, capacity));
            }

            // Playground
            for (int i=0; i < 2; i = i+1) { // 2 Playground
                int area = getRandomInt(30, 50);
                int capacity = getRandomInt(7, 8);
                village.addBuilding(new Playground(area, capacity));
            }

            // Autres

        }
        catch (VillageException exception) {
            System.out.println("Erreur lors de l'ajout du bâtiment: " + exception.getMessage());
        }
    }

    /**
     * Allows to initialize every actors of the village in the simulation
     */
    public static void initActors() {
        // Create multiple instances of each characters and creatures
        //------------- Characters
        int amountOfEachCharacter = 6;

        for (int i=0; i < amountOfEachCharacter; i++) {
            // Christmas Fairy
            actors.add(new ChristmasFairy(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
            // Imp (Prankster Imp)
            actors.add(new PranksterImp(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
            // Postal Elf
            actors.add(new PostalElf(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
            // Visiting Child
            actors.add(new VisitingChild(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
        }

        //------------- Creatures
        int amountOfEachCreatures = 6;

        for (int i=0; i < amountOfEachCreatures; i++) {
            // Living Snowman
            actors.add(new LivingSnowman(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
            // Werewolf
            int strength = 1;
            double impetuosity = 0.25;
            LevelStrategy strategy = new DefaultLevelStrategy();
            Actor myWerewolf = new Werewolf(getRandomName(), getRandomGender(), getRandomInt(15, 30), strength, impetuosity, strategy);
            actors.add(myWerewolf);
            // North Spirit
            actors.add(new NorthSpirit(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
            // Reindeer
            actors.add(new Reindeer(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
        }
    }

    /**
     * Allows to call all of the init methods for the different parts of the simulation
     */
    public static void initSimulation() {
        // Initializing buildings
        initBuildings();
        // Initializing actors
        initActors();
        //actors.add(new ChristmasFairy(getRandomName(), getRandomGender(), getRandomInt(15, 30)));
    }

    /**
     * Allows the user to control the action of Santa Claus to: Examine a building / Request a review / Transfer a character
     */
    public static void santaOrder() {
        try {
            System.out.println(ANSI_GREEN + "-----------------------------------------------------------------" + ANSI_RESET);
            System.out.println("What do you wish to do M. Santa Claus? (current date: "+hour*6+"h "+day+"/"+month+")");
            System.out.println(ANSI_YELLOW + "0 - View entire village");
            System.out.println("1 - Examine a building");
            System.out.println("2 - Request a review for a building");
            System.out.println("3 - Transfer a character between buildings");
            System.out.println("4 - Go to next simulation frame (resume simulation for 6 hours)");
            System.out.println("5 - Stop simulation" + ANSI_RESET);
            System.out.println("Write your choice:");

            Integer choosedOption = Integer.parseInt(terminalScanner.nextLine());
            
            switch (choosedOption) {
                case 0:
                    // Display all the village buildings
                    System.out.println("--> Here's the current status of the village");
                    for (Building building : village.getBuildings()) {
                        System.out.println(ANSI_PURPLE + building.toString() + ANSI_RESET);
                        // Display actors inside this building
                        for (Actor actor : building.getOccupants()) {
                            System.out.println("\t" + ANSI_RED + actor + ANSI_RESET);
                        }
                        // Display food inside the reserve
                        if (building instanceof StorageReserve) {
                            StorageReserve storage = (StorageReserve) building;
                            for (FoodType foodType : FoodType.values()) {
                                if (storage.getQuantity(foodType) > 0) {
                                    System.out.println("\t" + ANSI_CYAN + foodType.toString() + ": " + storage.getQuantity(foodType) + "/" + storage.getMaxQuantityPerFood() + ANSI_RESET);
                                }
                            }
                        }
                    }
                    // Display actors not in any buildings
                    System.out.println("Exterior:");
                    for (Actor actor : actors) {
                        if (actor.getCurrentBuilding() == null) {
                            System.out.println("\t" + ANSI_RED + actor + ANSI_RESET);
                        }
                    }
                    santaOrder();
                    break;
                case 1:
                    // Display the actors inside a building which is choosed
                    System.out.println("--> Examining building..");
                    System.out.println("--> Here's the current status of the village");
                    for (Building building : village.getBuildings()) {
                        System.out.println(ANSI_PURPLE + building.toString() + ANSI_RESET);
                    }
                    System.out.println("Enter the Id of the building you wish to examine:");
                    Integer choosedID = Integer.parseInt(terminalScanner.nextLine());
                    Building choosedBuilding = null;
                    for (Building buildingInVillage : village.getBuildings()) {
                        if (buildingInVillage.getId() == choosedID) {
                            choosedBuilding = buildingInVillage;
                            break;
                        }
                    }

                    // Display
                    if (choosedBuilding != null) {
                        System.out.println("--> Choosed building: " + ANSI_PURPLE + choosedBuilding + ANSI_RESET);
                        System.out.println("--> Characters in the building:");
                        for (Actor actor : choosedBuilding.getOccupants()) {
                            System.out.println("\t" + ANSI_RED + actor + ANSI_RESET);
                        }
                        // Display food inside the reserve
                        if (choosedBuilding instanceof StorageReserve) {
                            System.out.println("--> Food in the building:");
                            StorageReserve storage = (StorageReserve) choosedBuilding;
                            for (FoodType foodType : FoodType.values()) {
                                if (storage.getQuantity(foodType) > 0) {
                                    System.out.println("\t" + ANSI_CYAN + foodType.toString() + ": " + storage.getQuantity(foodType) + "/" + storage.getMaxQuantityPerFood() + ANSI_RESET);
                                }
                            }
                        }
                    } else {
                        System.out.println("Couldn't find any building with this ID sorry.");
                    }
                    santaOrder();
                    break;
                case 2:
                    // Request a review for a building
                    System.out.println("--> Requesting review..");
                    System.out.println("--> Here's the current status of the village");
                    for (Building building : village.getBuildings()) {
                        System.out.println(building.toString());
                    }
                    System.out.println("Enter the Id of the building you wish to request a review for:");
                    Integer examineID = Integer.parseInt(terminalScanner.nextLine());
                    Building examineBuilding = null;
                    for (Building buildingInVillage : village.getBuildings()) {
                        if (buildingInVillage.getId() == examineID) {
                            examineBuilding = buildingInVillage;
                            break;
                        }
                    }
                    if (examineBuilding != null) {
                        examineBuilding.setCleanliness(Cleanliness.GOOD);
                        System.out.println("--> Successfully cleaned building: " + examineBuilding);
                    } else {
                        System.out.println("Couldn't find any building with this ID sorry.");
                    }
                    santaOrder();
                    break;
                case 3:
                    // Transfer a character to different building
                    System.out.println("--> Transferring character..");

                    System.out.println("Enter the ID of the actor you want to move :");
                    Integer actorID = Integer.parseInt(terminalScanner.nextLine());
                    System.out.println("Enter the ID of building where the actor will be moved to :");
                    Integer buildingID = Integer.parseInt(terminalScanner.nextLine());

                    // Find actor and building targets
                    Actor actorToMove = getActorFromID(actorID);
                    Building buidingTarget = getBuildingFromID(buildingID);

                    if (actorToMove != null) {
                        if (buidingTarget != null) {
                            // Give order to the actor to move to the targetted building next frame
                            actorToMove.giveOrder(buidingTarget);
                            System.out.println("Successfully gived the order, he will follow it the next frame");
                        } else {
                            System.out.println("Could not find any building with the id #" + buildingID);
                        }
                    } else {
                        System.out.println("Could not find any actor with the id #" + actorID);
                    }

                    santaOrder();
                    break;
                case 4:
                    System.out.println("Resuming simulation..");
                    break;
                case 5:
                    simulationEnded = true;
                    break;
                default:
                    throw new Exception("Invalid user choice");
            }
        }
        catch (Exception exception) {
            System.err.println(exception.getMessage());
            santaOrder();
        }
    }

    /**
     * Categories of buildings :
     * 
     * Sleeping Building -> Dormitory, Enclosure
     * Working Building -> Confectionery, Workshop, PostOffice
     * Entertainement Building -> Playground, MagicSchool, ToyShop
     * Important Building -> SantaHouse, ClockTower, StorageReserve
     */

    /**
     * Drop building cleanliness if a threshold is exceeded (amount of characters inside the building)
     */
    public static void buildingCheckCleanliness(Building building, int threshold) {
        if (building.getOccupants().size() > threshold) {
            switch (building.getCleanliness()) {
                case Cleanliness.GOOD:
                    building.setCleanliness(Cleanliness.CORRECT);
                    break;
                case Cleanliness.CORRECT:
                    building.setCleanliness(Cleanliness.BAD);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Tells if a building is a sleeping building
     */
    public static boolean IsSleepingBuilding(Building building) {
        return (building instanceof Dormitory || building instanceof Enclosure);
    }
    /**
     * Returns a building in which an actor can sleep in
     */
    public static Building getSleepingBuilding(Actor actor) {
        Building found = null;
        for (Building aBuilding : village.getBuildings()) {
            if (aBuilding.canAccept(actor) && IsSleepingBuilding(aBuilding)) {
                // Only keep the building with the least amount of people inside
                if (found != null) {
                    if (aBuilding.getCapacity()-aBuilding.getOccupantCount() > found.getCapacity()-found.getOccupantCount()) {
                        found = aBuilding;
                    }
                } else {
                    found = aBuilding;
                }
            }
        }
        if (found != null && (found.getCapacity()-found.getOccupantCount() == 0)) {
            found = null;
        }
        return found;
    }

    /**
     * Tells if a building is an entertainement building
     */
    public static boolean IsWorkingBuilding(Building building) {
        return (building instanceof Confectionery || building instanceof Workshop || building instanceof PostOffice);
    }
    /**
     * Returns a building in which an actor can work in
     */
    public static Building getWorkingBuilding(Actor actor) {
        Building found = null;
        for (Building aBuilding : village.getBuildings()) {
            if (aBuilding.canAccept(actor) && IsWorkingBuilding(aBuilding)) {
                // Only keep the building with the least amount of people inside
                if (found != null) {
                    if (aBuilding.getCapacity()-aBuilding.getOccupantCount() > found.getCapacity()-found.getOccupantCount()) {
                        found = aBuilding;
                    }
                } else {
                    found = aBuilding;
                }
            }
        }
        if (found != null && (found.getCapacity()-found.getOccupantCount() == 0)) {
            found = null;
        }
        return found;
    }

    /**
     * Tells if a building is an entertainement building
     */
    public static boolean IsEntertainementBuilding(Building building) {
        return (building instanceof Playground || building instanceof MagicSchool || building instanceof ToyShop);
    }
    /**
     * Returns a building in which an actor can entertain itself in
     */
    public static Building getEntertainementBuilding(Actor actor) {
        Building found = null;
        for (Building aBuilding : village.getBuildings()) {
            if (aBuilding.canAccept(actor) && IsEntertainementBuilding(aBuilding)) {
                // Only keep the building with the least amount of people inside
                if (found != null) {
                    if (aBuilding.getCapacity()-aBuilding.getOccupantCount() > found.getCapacity()-found.getOccupantCount()) {
                        found = aBuilding;
                    }
                } else {
                    found = aBuilding;
                }
            }
        }
        if (found != null && (found.getCapacity()-found.getOccupantCount() == 0)) {
            found = null;
        }
        return found;
    }

    /**
     * Returns the total amount of food stored in the village
     */
    public static int getVillageTotalFood() {
        int totalFood = 0;
        for (Building building : village.getBuildings()) {
            if (building instanceof StorageReserve) {
                totalFood+=((StorageReserve)building).getTotalFoodCount();
            }
        }
        return totalFood;
    }

    private static int lastSimulationFrameTotalFood = 0; // Per simulation frame
    /**
     * Allows to make the simulation move from a single step
     */
    public static void stepSimulation() {
        // Change time
        hour+=1; // Move time by 6 hours
        if (hour >= 4) {
            hour = 0; // Midnight
            day+=1;
        }
        if (day > 30) {
            day = 1;
            month+=1;
        }
        if (month > 12) {
            month = 1;
        }

        // Detect if it's currently a love "season"
        boolean loveSeason = false;
        if (day == 10 || day == 20 || day == 30) {
            //loveSeason = true;
        }

        // Display date
        System.out.println(ANSI_GREEN + "-----------------------------------------------------------------" + ANSI_RESET);
        System.out.println("Resuming simulation...");
        System.out.println("Date actuelle: " + hour*6 + "h " + day + "/" + month);

        // Actors make random sounds
        emitRandomActorSounds();

        // Waking up
        if (hour == 1) { // 6h
            // Everyone exit it's current building
            for (Building building : village.getBuildings()) {
                //----- Building cleanliness goes down
                buildingCheckCleanliness(building, 3); // More than 3 characters -> Drop cleanliness
                //----- Make all actors exit the building
                List<Actor> list = new ArrayList<>(building.getOccupants());
                for (Actor actorInBuilding : list) {
                    // Exit building
                    actorInBuilding.move(null);
                }
            }
        }

        // Working
        if (hour == 2) { // 12h
            // Move every actor into a working building + work
            for (Actor actor : actors) {
                Building workBuilding = getWorkingBuilding(actor);
                if (workBuilding != null) {
                    //----- Enter
                    actor.move(workBuilding);

                    if (actor.getCurrentBuilding() == workBuilding) {
                        //----- Work
                        actor.doActivity(Activity.WORK, village);
                    }
                }
            }
        }

        // Wandering
        if (hour == 3) { // 18h
            //----- Buildings cleanliness goes down
            for (Building building : village.getBuildings()) {
                buildingCheckCleanliness(building, 3); // More than 3 characters -> Drop cleanliness
            }

            // Move every actor outside the working buildings
            for (Actor actor : actors) {
                Building currentBuilding = actor.getCurrentBuilding();
                if (currentBuilding != null) {
                    if (IsWorkingBuilding(currentBuilding) == true) {
                        // Exit building
                        actor.move(null);
                    }
                }
            }

            // Move every actor into an entertainement building to entertain and eat
            for (Actor actor : actors) {
                Building entertainementBuilding = getEntertainementBuilding(actor);
                if (entertainementBuilding != null) {
                    //----- Enter
                    actor.move(entertainementBuilding);

                    if (actor.getCurrentBuilding() == entertainementBuilding) {
                        //----- Restore
                        // Get the storage reserve with the most food in the village
                        StorageReserve storageReserve = null;
                        for (Building building : village.getBuildings()) {
                            if (building instanceof StorageReserve) {
                                if (((StorageReserve)building).getTotalFoodCount() > 0) {
                                    if (storageReserve != null) {
                                        if (((StorageReserve)building).getTotalFoodCount() > storageReserve.getTotalFoodCount()) {
                                            // This storage reserve has more food than the current one
                                            storageReserve = (StorageReserve) building;
                                        }
                                    } else {
                                        // No current storage reserve
                                        storageReserve = (StorageReserve) building;
                                    }
                                }
                            }
                        }
                        // Take a random food from the storage reserve
                        Food newFood = null;
                        if (storageReserve != null) {
                            for (FoodType foodType : FoodType.values()) {
                                if (storageReserve.getQuantity(foodType) >= 1 && newFood == null) {
                                    // Restore
                                    try {
                                        storageReserve.takeFood(foodType, 1);
                                        newFood = new Food(foodType);
                                    } catch (InsufficientFoodException exception) {
                                        System.err.println("Not enough food in the reserve to eat");
                                    }
                                    break;
                                }
                            }
                        }
                        actor.restore(newFood);
                        //----- Entertain
                        actor.doActivity(Activity.PLAY, village);
                    }
                }
            }
        }

        // Sleeping
        if (loveSeason == false && hour == 0) { // 24h/0h
            //----- Buildings cleanliness goes down
            for (Building building : village.getBuildings()) {
                buildingCheckCleanliness(building, 3); // More than 3 characters -> Drop cleanliness
            }

            // Move every actor outside the entertainement buildings
            for (Actor actor : actors) {
                Building currentBuilding = actor.getCurrentBuilding();
                if (currentBuilding != null) {
                    if (IsEntertainementBuilding(currentBuilding) == true) {
                        // Exit building
                        actor.move(null);
                    }
                }
            }

            // Move every actor into a sleeping building
            for (Actor actor : actors) {
                Building sleepingBuilding = getSleepingBuilding(actor);
                if (sleepingBuilding != null) {
                    //----- Enter
                    actor.move(sleepingBuilding);

                    if (actor.getCurrentBuilding() == sleepingBuilding) {
                        //----- Sleep
                        actor.doActivity(Activity.SLEEP, village);
                    }
                }
            }

        } else if (loveSeason == true && hour == 0) { // 24h/0h
            // Reproduction "season"

            List<Integer> alreadyMatchedIds = new ArrayList<>();
            List<Actor> children = new ArrayList<>();
            // Loop on every female character (because mens don't choose)
            for (Actor femaleChar : actors) {
                if (femaleChar.getGender() == Gender.FEMALE) {
                    // Loop through every male character
                    for (Actor maleChar : actors) {
                        if (maleChar.getGender() == Gender.MALE) {
                            // Different gender so they can't be the same character
                            // Check if they are already taken
                            if ((femaleChar.getAge() >= 20 && maleChar.getAge() >= 20 ) && (!alreadyMatchedIds.contains(femaleChar.getId())) && (!alreadyMatchedIds.contains(maleChar.getId()))) {
                                // Match
                                alreadyMatchedIds.add(femaleChar.getId());
                                alreadyMatchedIds.add(maleChar.getId());
                                Building sleepingBuilding = getSleepingBuilding(maleChar);
                                if (sleepingBuilding.getCapacity()-sleepingBuilding.getOccupantCount() >= 3) {
                                    // There's enough space for them to both sleep in this building
                                    //----- Enter
                                    femaleChar.move(sleepingBuilding);
                                    maleChar.move(sleepingBuilding);
                                    //----- Reproduce
                                    // Create child
                                    String childName = getRandomName();
                                    Gender childGender = getRandomGender();
                                    // Create child of the same type as the female character
                                    Actor child = femaleChar.createChild(childName, childGender);
                                    children.add(child);
                                    child.move(sleepingBuilding);

                                    //----- Sleep
                                    femaleChar.doActivity(Activity.SLEEP, village);
                                    maleChar.doActivity(Activity.SLEEP, village);

                                }
                            }
                        }
                    }
                }
            }
            actors.addAll(children);
        }

        // Every character hunger goes up by 1
        for (Actor actor : actors) {
            actor.setHunger(actor.getHunger()+1);
        }

        // Every character tiredness goes up by 1
        for (Actor actor : actors) {
            actor.setTiredness(actor.getTiredness()+1);
        }

        // Every character age goes up by 1
        for (Actor actor : actors) {
            actor.setAge(actor.getAge()+1);
        }

        // Imp randomly turn into prankster imp
        impRandomlyTransformate();

        // Every character too old / too hungry / too tired dies
        List<Actor> deceasedActors = new ArrayList<>();
        for (Actor actor : actors) {
            if (actor.getHunger() > 12) {
                // Dies from hunger
                deceasedActors.add(actor);
            } else if (actor.getTiredness() >10) {
                // Dies from tiredness
                deceasedActors.add(actor);
            } else if (actor.getAge() > 60) {
                if (getRandomInt(1, 5) == 1) {
                    // Dies from old age
                    deceasedActors.add(actor);
                }
            }
        }
        actors.removeAll(deceasedActors);

        // Print conclusion of each frame
        if (hour == 1) { // Every actor woke up

        } else if (hour == 2) { // Everyone work
            System.out.println("--> Food produced during the workshift: " + (getVillageTotalFood()-lastSimulationFrameTotalFood));
        } else if (hour == 3) { // Everyone entertain
            System.out.println("--> Food consumed during the afternoon: " + (lastSimulationFrameTotalFood-getVillageTotalFood()));
        } else if (hour == 0) { // Everyone sleep
            int totalMagic = 0;
            for (Actor actor : actors) {
                totalMagic+=actor.getXmasMagic();
            }
            
            System.out.println("--> Everyone went to sleep, here's the village scores for this day :");
            System.out.println("Total christmas magic in the village: " + totalMagic);
            System.out.println("Total food quantity left in the storages: " + getVillageTotalFood());
        }

        // Deaths
        if (deceasedActors.size() > 0) {
            System.out.println("List of actors that died: ");
            for (Actor actor : deceasedActors) {
                System.out.println("\t" + ANSI_RED + actor + ANSI_RESET);
            }
        }

        lastSimulationFrameTotalFood = getVillageTotalFood();
    }

    /**
     * Main function
     * @param args
     */
    public static void main(String[]args) {
        // Init
        initSimulation();
        // Run the simulation for n steps
        while (!simulationEnded) {
            // Santa Claus actions
            santaOrder();
            if (!simulationEnded) {
                // Step
                stepSimulation();
                System.out.println(ANSI_GREEN + "-----------------------------------------------------------------" + ANSI_RESET);
                System.out.println("HO HO HO, 6 hours have now passed.");
            }
        }
        System.out.println(ANSI_GREEN + "-----------------------------------------------------------------" + ANSI_RESET);
        System.out.println("End of simulation...");

        terminalScanner.close();
        // Display
        displayActors();
    }
}

