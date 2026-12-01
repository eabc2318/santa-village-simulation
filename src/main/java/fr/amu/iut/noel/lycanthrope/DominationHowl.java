package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * Howl expressing domination over a target.
 *
 * @param emitter the lycanthrope howling
 * @param target the lycanthrope the howl is aimed at
 */
public record DominationHowl(Lycanthrope emitter, Lycanthrope target) implements Howl {

    @Override
    public String describe() {
        return emitter.getName() + " howls: domination over " + target.getName();
    }
}
