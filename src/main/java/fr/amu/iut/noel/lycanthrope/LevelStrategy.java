package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.creatures.Lycanthrope;

/** Strategy computing the subjective "level" of a lycanthrope (Strategy design pattern). */
@FunctionalInterface
public interface LevelStrategy {

    /** Level of the lycanthrope (higher is better). */
    double levelOf(Lycanthrope lycanthrope);
}
