package fr.amu.iut.noel.lycanthrope;

/** Subject of the Observer pattern: sends a howl to every listener. */
public interface HowlBroadcaster {

    /** Broadcasts a howl; it is heard from anywhere. */
    void broadcast(Howl howl);
}
