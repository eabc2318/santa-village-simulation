package fr.amu.iut.noel.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import fr.amu.iut.noel.character.VisitingChild;

public class ActorTest {
    @Test
    void actorId_Get() {
        Actor actor = new VisitingChild("Bob", Gender.MALE, 19);
        assertEquals(actor.getId(), 1);
    }

    @Test
    void actorName_SetGet() {
        Actor actor = new VisitingChild("Bob", Gender.MALE, 19);
        assertEquals(actor.getName(), "Bob");
        actor.setName("Lucie");
        assertEquals(actor.getName(), "Lucie");
    }

    @Test
    void actorGender_SetGet() {
        Actor actor = new VisitingChild("Bob bisexual", Gender.MALE, 19);
        assertEquals(actor.getGender(), Gender.MALE);
        actor.setGender(Gender.FEMALE);
        assertEquals(actor.getGender(), Gender.FEMALE);
    }

    @Test
    void actorAge_SetGet() {
        Actor actor = new VisitingChild("Bobold", Gender.MALE, 19);
        assertEquals(actor.getAge(), 19);
        actor.setAge(20);
        assertEquals(actor.getAge(), 20);
    }

    @Test
    void actorHunger_SetGet() {
        Actor actor = new VisitingChild("Bird game 3 le dévoreur", Gender.MALE, 21);
        assertEquals(actor.getHunger(), 0);
        actor.setHunger(1020);
        assertEquals(actor.getHunger(),1020);
    }

    @Test
    void actorTiredness_SetGet() {
        Actor actor = new VisitingChild("Nicolas le corbeau dormeur", Gender.MALE, 19);
        assertEquals(actor.getTiredness(), 0);
        actor.setTiredness(8);
        assertEquals(actor.getTiredness(),8);
    }

    @Test
    void actorXmasMagic_SetGet() {
        Actor actor = new VisitingChild("Ewan le corbeau magicien", Gender.MALE, 19);
        assertEquals(actor.getXmasMagic(), 0);
        actor.setXmasMagic(898);
        assertEquals(actor.getXmasMagic(),898);
    }

    @Test
    void actor_modifyXmasMagic() {
        Actor actor = new VisitingChild("Nina la magicienne", Gender.FEMALE, 21);
        assertEquals(actor.getXmasMagic(), 0);
        actor.modifyXmasMagic(53);
        assertEquals(actor.getXmasMagic(),53);
        actor.modifyXmasMagic(-4);
        assertEquals(actor.getXmasMagic(),49);
    }

    @Test
    void actor_eatFood() {
        Actor actor = new VisitingChild("Aurèle le gourmand", Gender.MALE, 19);
        assertEquals(actor.getHunger(),0);

        actor.setHunger(50);
        Food marshmallow = new Food(FoodType.MARSHMALLOW);
        Food candy = new Food(FoodType.CANDY);
        actor.eat(marshmallow);
        actor.eat(candy);

        int targetHunger = 50-marshmallow.getNutritionValue()-candy.getNutritionValue();

        assertEquals(actor.getHunger(), Math.max(targetHunger, 0));
    }

    @Test
    void actor_restore() {
        Actor actor = new VisitingChild("Aurèle le gourmand", Gender.MALE, 19);
        assertEquals(actor.getHunger(),0);

        actor.setHunger(50);
        actor.setTiredness(8);

        Food marshmallow = new Food(FoodType.MARSHMALLOW);
        Food candy = new Food(FoodType.CANDY);

        actor.restore(marshmallow);
        actor.restore(candy);

        int targetHunger = 50-marshmallow.getNutritionValue()-candy.getNutritionValue();
        int targetTiredness = 6;

        assertEquals(actor.getHunger(), Math.max(targetHunger, 0));
        assertEquals(actor.getTiredness(), Math.max(targetTiredness, 0));
    }

}
