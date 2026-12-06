package fr.amu.iut.noel.lycanthrope;

/** Level = age coefficient x strength + 2 x domination factor + 0.5 per rank above omega. */
public class DefaultLevelStrategy implements LevelStrategy {

    @Override
    public double levelOf(Werewolf werewolf) {
        Rank rank = werewolf.getRank();
        double rankBonus = rank == null ? 0 : (Rank.OMEGA.ordinal() - rank.ordinal()) * 0.5;
        return werewolf.getAgeCategory().getLevelCoefficient() * werewolf.getStrength()
                + 2.0 * werewolf.getDominationFactor() + rankBonus;
    }
}
