package fr.amu.iut.noel.lycanthrope;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

import fr.amu.iut.noel.creatures.Lycanthrope;
import fr.amu.iut.noel.model.Creature;
import fr.amu.iut.noel.model.Gender;

/** A werewolf: member of a pack, or loner. */
public class Werewolf extends Lycanthrope implements HowlListener {
    /** Bound of the domination factor (it is kept in [-MAX_FACTOR, MAX_FACTOR]). */
    public static final int MAX_FACTOR = 10;

    private final double impetuosity;       // in [0, 0.5]
    private final LevelStrategy levelStrategy;
    private int strength;
    private int dominationFactor;           // dominations performed - dominations suffered
    private Rank rank;                      // null for a loner
    private Pack pack;                      // null for a loner

    public Werewolf(String name, Gender gender, int ageYears, int strength,
                    double impetuosity, LevelStrategy levelStrategy) {
        super(name, gender, ageYears);
        this.strength = strength;
        this.impetuosity = impetuosity;
        this.levelStrategy = levelStrategy;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getAgeYears() {
        return getAge();
    }

    public void incrementAge() {
        setAge(getAge() + 1);
    }

    public AgeCategory getAgeCategory() {
        return AgeCategory.fromAge(getAge());
    }

    public boolean isYoung() {
        return getAgeCategory() == AgeCategory.YOUNG;
    }

    public boolean isAdult() {
        return getAgeCategory() == AgeCategory.ADULT;
    }

    public double getImpetuosity() {
        return impetuosity;
    }

    public int getDominationFactor() {
        return dominationFactor;
    }

    public void setDominationFactor(int value) {
        dominationFactor = Math.max(-MAX_FACTOR, Math.min(MAX_FACTOR, value));
    }

    public Rank getRank() {
        return rank;
    }

    public void setRank(Rank rank) {
        this.rank = rank;
    }

    public Pack getPack() {
        return pack;
    }

    public void setPack(Pack pack) {
        this.pack = pack;
    }

    public boolean isLoner() {
        return pack == null;
    }

    public boolean isOmega() {
        return rank == Rank.OMEGA;
    }

    /** Subjective quality of this werewolf (age, strength, domination factor and rank). */
    public double level() {
        return levelStrategy.levelOf(this);
    }

    /** True if this werewolf thinks the target is weaker or equal (impetuosity makes it optimistic). */
    public boolean thinksWeakerOrEqual(Werewolf target) {
        return target.getStrength() <= getStrength() * (1 + impetuosity);
    }

    /** Probability to leave the pack for good when turning into a human (lower level, higher risk). */
    public double departureProbability() {
        return Math.max(0.05, 0.5 - level() / 100.0);
    }

    public String describe() {
        return String.format("%-9s %s %-5s %2d y | strength %2d | factor %+d | rank %s | level %.1f",
                getName(), getGender(), getAgeCategory().getLabel(), getAgeYears(), getStrength(),
                dominationFactor, rank == null ? "loner" : String.valueOf(rank.getSymbol()), level());
    }

    public void howl(Howl howl) {
        if (howl.emitter() != this) {
            throw new IllegalArgumentException("a werewolf can only emit its own howls");
        }
        if (pack != null) {
            for (Werewolf member : pack.getMembers()) {
                member.onHowl(howl);
            }
        }
    }

    @Override
    public void emitSound() {
        Howl howl = new PackHowl(this, false);
        System.out.println(howl.describe());
        howl(howl);
    }

    /** Whether this werewolf is able to hear howls (a young one is not). */
    public boolean canHear() {
        return getAgeCategory() != AgeCategory.YOUNG;
    }

    @Override
    public void onHowl(Howl howl) {
        if (!canHear() || howl.emitter() == this) {
            return;
        }
        if (howl instanceof PackHowl packHowl) {
            if (!packHowl.reply() && pack != null
                    && (pack == packHowl.emitter().getPack() || ThreadLocalRandom.current().nextDouble() < 0.3)) {
                howl(new PackHowl(this, true));
            }
        } else if (howl instanceof DominationHowl) {
            /* the reaction is decided by the pack */
        } else if (howl instanceof SubmissionHowl) {
            /* nothing to answer */
        } else if (howl instanceof AggressionHowl) {
            /* nothing to answer */
        }
    }

    /** Leaves the pack and becomes a loner (no rank any more). */
    public void leavePack() {
        if (pack == null) {
            return;
        }
        pack.removeMember(this);
    }

    public Optional<Creature> transformIntoHuman() {
        if (ThreadLocalRandom.current().nextDouble() >= departureProbability()) {
            return Optional.empty();
        }
        if (pack != null) {
            pack.removeMember(this);
        }
        return Optional.empty();
    }

    /** Ages by one year: strength grows while young, decreases when old. */
    public void ageOneYear() {
        AgeCategory before = getAgeCategory();
        incrementAge();
        if (getAgeYears() <= 4) {
            setStrength(getStrength() + 2);
        } else if (getAgeCategory() == AgeCategory.OLD) {
            setStrength(getStrength() - 1);
        }
        if (before != getAgeCategory()) {
            // transition handled by caller/village if needed
        }
    }

    /** The domination factor slowly goes back to 0. */
    public void relaxDominationFactor() {
        if (dominationFactor != 0 && ThreadLocalRandom.current().nextBoolean()) {
            setDominationFactor(dominationFactor - Integer.signum(dominationFactor));
        }
    }
}
