package fr.amu.iut.noel.lycanthrope;

import java.util.Objects;
import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * Howl expressing belonging to a pack.
 */
public class PackHowl implements Howl {

    private final Lycanthrope emitter;
    private final boolean reply;

    /**
     * Creates a pack howl.
     *
     * @param emitter the lycanthrope howling
     * @param reply   true if it answers another pack howl (an answer triggers no other answer)
     */
    public PackHowl(Lycanthrope emitter, boolean reply) {
        this.emitter = emitter;
        this.reply = reply;
    }

    public Lycanthrope emitter() {
        return emitter;
    }

    public boolean reply() {
        return reply;
    }

    @Override
    public String describe() {
        return emitter.getName() + " howls: pack belonging" + (reply ? " (reply)" : "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PackHowl other)) return false;
        return reply == other.reply && Objects.equals(emitter, other.emitter);
    }

    @Override
    public int hashCode() {
        return Objects.hash(emitter, reply);
    }

    @Override
    public String toString() {
        return "PackHowl[emitter=" + emitter + ", reply=" + reply + "]";
    }
}