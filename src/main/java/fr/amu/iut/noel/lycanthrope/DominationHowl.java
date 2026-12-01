package fr.amu.iut.noel.lycanthrope;

import java.util.Objects;
import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * Howl expressing domination over a target.
 */
public class DominationHowl implements Howl {

    private final Lycanthrope emitter;
    private final Lycanthrope target;

    /**
     * Creates a domination howl.
     *
     * @param emitter the lycanthrope howling
     * @param target  the lycanthrope the howl is aimed at
     */
    public DominationHowl(Lycanthrope emitter, Lycanthrope target) {
        this.emitter = emitter;
        this.target = target;
    }

    @Override
    public Lycanthrope emitter() {
        return emitter;
    }

    public Lycanthrope target() {
        return target;
    }

    @Override
    public String describe() {
        return emitter.getName() + " howls: domination over " + target.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DominationHowl other)) return false;
        return Objects.equals(emitter, other.emitter) && Objects.equals(target, other.target);
    }

    @Override
    public int hashCode() {
        return Objects.hash(emitter, target);
    }

    @Override
    public String toString() {
        return "DominationHowl[emitter=" + emitter + ", target=" + target + "]";
    }
}