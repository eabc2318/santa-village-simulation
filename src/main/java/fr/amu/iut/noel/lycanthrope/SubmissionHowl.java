package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * Howl expressing submission, in answer to a domination howl.
 *
 * @param emitter the lycanthrope howling
 * @param target the lycanthrope the howl is aimed at
 */
public record SubmissionHowl(Lycanthrope emitter, Lycanthrope target) implements Howl {

    @Override
    public String describe() {
        return emitter.getName() + " howls: submission to " + target.getName();
    }
}
