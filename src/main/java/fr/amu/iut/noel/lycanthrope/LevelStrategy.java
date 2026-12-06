package fr.amu.iut.noel.lycanthrope;

/** Strategy computing the subjective "level" of a werewolf (Strategy design pattern). */
public interface LevelStrategy {

    /** Level of the werewolf (higher is better). */
    double levelOf(Werewolf werewolf);
}
