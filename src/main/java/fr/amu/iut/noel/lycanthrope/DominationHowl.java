package fr.amu.iut.noel.lycanthrope;

import java.util.Objects;

/**
 * Howl expressing domination over a target.
 */
public class DominationHowl implements Howl {

    private final Werewolf emitter;
    private final Werewolf target;

    /**
     * Creates a domination howl.
     *
     * @param emitter the werewolf howling
     * @param target  the werewolf the howl is aimed at
     */
    public DominationHowl(Werewolf emitter, Werewolf target) {
        this.emitter = emitter;
        this.target = target;
    }

    @Override
    public Werewolf emitter() {
        return emitter;
    }

    public Werewolf target() {
        return target;
    }

    @Override
    public String describe() {
        return emitter.getName() + " howls: domination over " + target.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DominationHowl other)){
         return false;
        }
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
