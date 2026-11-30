package fr.amu.iut.noel.lycanthrope;

import fr.amu.iut.noel.creatures.Lycanthrope;

/** Level = age coefficient x strength + 2 x domination factor + 0.5 per rank above omega. */
public class DefaultLevelStrategy implements LevelStrategy {

    @Override
    public double levelOf(Lycanthrope lycanthrope) {
        Rank rank = lycanthrope.getRank();
        double rankBonus = rank == null ? 0 : (Rank.OMEGA.ordinal() - rank.ordinal()) * 0.5;
        return lycanthrope.getAgeCategory().getLevelCoefficient() * lycanthrope.getStrength()
                + 2.0 * lycanthrope.getDominationFactor() + rankBonus;
    }
}
