package fr.amu.iut.noel.lycanthrope;

/** Observer of howls (Observer design pattern). */
public interface HowlListener {

    /** Called when a howl is perceived. */
    void onHowl(Howl howl);
}
