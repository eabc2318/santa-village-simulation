package fr.amu.iut.noel.lycanthrope;

/**
 * A howl emitted by a werewolf.
 */
public interface Howl {

    /** The werewolf emitting the howl. */
    Werewolf emitter();

    /** Human readable description. */
    String describe();
}
