package fr.amu.iut.noel.simulation;

import fr.amu.iut.noel.model.*;
import fr.amu.iut.noel.character.*;
import fr.amu.iut.noel.creatures.*;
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
    private static int day = 27;
    private static int month = 11;
    private static int year = 2026;

    // private SantaClaus santa = new SantaClaus();
    // private Building[] buildings = ;
    private static List<Actor> actors = new ArrayList<>();
    private static final SantaVillage village = new SantaVillage(2500.0, 200);

    private static Random generator = Random.from(RandomGenerator.getDefault());

    private static Scanner terminalScanner = new Scanner(System.in);  // Create a Scanner object (terminal input)

    /**
     * Allows to randomly get a number between a min and max value
     */
    private static int getRandomInt(int min, int max) {
        return generator.nextInt(min, max);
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
             "Morty",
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
            System.out.println(actor);
        }
    }
    public static void displayActors(Building building) {
        System.out.println("Acteurs actuelles dans ce bâtiment:");
        for (Actor actor : building.getOccupants()) {
            System.out.println(actor);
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
     * Allows to initialize every building of the village in the simulation
     */
    public static void initBuildings() {
        try {
            // Batîments uniques
            village.addBuilding(SantaHouse.getInstance()); // Only one Santa House
            village.addBuilding(ClockTower.getInstance()); // Only one ClockTower

            // Chalets (Dortoirs)
            for (int i=0; i < 3; i = i+1) { // 3 Chalets

            }

            // Enclos
            for (int i=0; i < 4; i = i+1) { // 4 Enclots (One for each creature)
                
            }

            // Confectionery
            for (int i=0; i < 2; i = i+1) { // 2 Confectionery
                int area = getRandomInt(50, 100);
                int capacity = getRandomInt(6, 10);
                village.addBuilding(new Confectionery(area, capacity));
            }

            // Workshop
            for (int i=0; i < 2; i = i+1) { // 2 Workshop
                int area = getRandomInt(60, 150);
                int capacity = getRandomInt(7, 10);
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

            // Réserves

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
    }

    /**
     * Allows the user to control the action of Santa Claus to: Examine a building / Request a review / Transfer a character
     */
    public static void santaOrder() {
        try {
            System.out.println("What do you wish to do M. Santa Claus?");
            System.out.println("1 - Examine a building");
            System.out.println("2 - Request a review for a building");
            System.out.println("3 - Transfer a character between buildings");
            System.out.println("4 - Go to next day (resume simulation for a day)");

            Integer choosedOption = Integer.parseInt(terminalScanner.nextLine());

            switch (choosedOption) {
                case 1:
                    System.out.println("Examining building..");
                    // TODO: 

                    break;
                case 2:
                    System.out.println("Requesting review..");
                    // TODO: 

                    break;
                case 3:
                    System.out.println("Transferring character..");
                    // TODO: 
                    System.out.println("Enter the ID of the actor you want to move :");
                    Integer actorID = Integer.parseInt(terminalScanner.nextLine());
                    System.out.println("Enter the ID of building where the actor will be moved to :");
                    Integer buildingID = Integer.parseInt(terminalScanner.nextLine());

                    //Actor actorToMove = getActorFromID(actorID);
                    //Building buidingTarget = null;

                    break;
                case 4:
                    System.out.println("Resuming simulation..");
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
     * Allows to make the simulation move from a single step
     */
    public static void stepSimulation() {
        // Change time
        day+=1;
        if (day > 30) {
            day = 1;
            month+=1;
        }
        if (month > 12) {
            month = 1;
            year+=1;
        }

        // Display date
        System.out.println("Date actuelle: " + day + "/" + month + "/" + year);
        
    }

    /**
     * Main function
     * @param args
     */
    public static void main(String[]args) {
        // Init
        initSimulation();
        // Run the simulation for n steps
        int n = 10;
        for (int i=1; i < n; i++) {
            // Santa Claus actions
            santaOrder();
            // Step
            stepSimulation();
        }
        terminalScanner.close();
        // Display
        displayActors();
    }
}

