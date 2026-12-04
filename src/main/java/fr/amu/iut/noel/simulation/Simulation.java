package fr.amu.iut.noel.simulation;

import fr.amu.iut.noel.model.*;
import fr.amu.iut.noel.character.*;
import fr.amu.iut.noel.lycanthrope.DefaultLevelStrategy;
import fr.amu.iut.noel.lycanthrope.LevelStrategy;
import fr.amu.iut.noel.lycanthrope.Werewolf;

import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private static int day = 27;
    private static int month = 11;
    private static int year = 2026;

    // private SantaClaus santa = new SantaClaus();
    // private Building[] buildings = ;
    private static List<Actor> actors = new ArrayList<>();

    /**
     * Allows to display all the actors currently in the simulation
     */
    public static void displayActors() {
        System.out.println("Acteurs actuelles dans la simulation:");
        int creatureCount = 0;
        int humanoidCount = 0;
        for (Actor actor : actors) {
            if (actor instanceof Creature) {
                creatureCount+=1;
            } else if (actor instanceof Humanoid) {
                humanoidCount+=1;
            } else {
                System.out.println(actor.getClass());
            }
        }
        System.out.println("Il y a: " + creatureCount + " creatures");
        System.out.println("Il y a: " + humanoidCount + " humanoïdes");
    }

    /**
     * Allows to initialize every building of the village in the simulation
     */
    public static void initBuildings() {

    }

    /**
     * Allows to initialize every actors of the village in the simulation
     */
    public static void initActors() {
        Actor ewanPrankeur = new PranksterImp("Ewan", Gender.MALE, 19);

        LevelStrategy level = new DefaultLevelStrategy();
        Actor thomasLycanthrope = new Werewolf("Thomas", Gender.MALE, 19, 9, 0.25, level);

        actors.add(ewanPrankeur);
        actors.add(thomasLycanthrope);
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
            stepSimulation();
        }
        // Display
        displayActors();
    }
}

