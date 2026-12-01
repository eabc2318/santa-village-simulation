package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * Howl expressing aggressiveness, in answer to a domination howl or towards an omega.
 *
 * @param emitter the lycanthrope howling
 * @param target the lycanthrope the howl is aimed at
 */
public record AggressionHowl(Lycanthrope emitter, Lycanthrope target) implements Howl {

    @Override
    public String describe() {
        return emitter.getName() + " howls: aggression towards " + target.getName();
    }
}
