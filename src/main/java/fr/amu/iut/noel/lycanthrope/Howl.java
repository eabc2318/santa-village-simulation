import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * A howl emitted by a lycanthrope.
 */
public interface Howl {

    /** The lycanthrope emitting the howl. */
    Lycanthrope emitter();

    /** Human readable description. */
    String describe();
}
