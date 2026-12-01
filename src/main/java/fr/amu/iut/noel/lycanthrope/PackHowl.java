package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * Howl expressing belonging to a pack.
 *
 * @param emitter the lycanthrope howling
 * @param reply true if it answers another pack howl (an answer triggers no other answer)
 */
public record PackHowl(Lycanthrope emitter, boolean reply) implements Howl {

    @Override
    public String describe() {
        return emitter.getName() + " howls: pack belonging" + (reply ? " (reply)" : "");
    }
}
