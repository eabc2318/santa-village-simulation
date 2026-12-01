import fr.amu.iut.noel.creatures.Lycanthrope;

/**
 * A howl. Sealed type: only the four howls below exist, so a {@code switch} over a howl
 * is checked exhaustively by the compiler.
 */
public sealed interface Howl permits PackHowl, DominationHowl, SubmissionHowl, AggressionHowl {

    /** The lycanthrope emitting the howl. */
    Lycanthrope emitter();

    /** Human readable description. */
    String describe();
}
