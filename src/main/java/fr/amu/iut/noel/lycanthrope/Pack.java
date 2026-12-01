package fr.amu.iut.noel.lycanthrope;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import fr.amu.iut.noel.building.Enclosure;
import fr.amu.iut.noel.creatures.Lycanthrope;
import fr.amu.iut.noel.exception.NoAlphaPairException;
import fr.amu.iut.noel.exception.VillageException;
import fr.amu.iut.noel.model.Gender;

/**
 * A pack of lycanthropes living in an enclosure (at most one pack per enclosure), with a strict
 * hierarchy led by an alpha pair.
 */
public class Pack {
    private static final AtomicInteger COUNTER = new AtomicInteger();

    private final int id = COUNTER.incrementAndGet();
    private final Enclosure enclosure;
    private final List<Lycanthrope> members = new ArrayList<>();
    private AlphaPair alphaPair;
    private boolean hasGivenBirth;   // a litter was born during the current mating season

    /** Creates an empty pack living in the enclosure. */
    public Pack(Enclosure enclosure) {
        this.enclosure = enclosure;
    }

    /** Returns the enclosure of the pack. */
    public Enclosure getEnclosure() {
        return enclosure;
    }

    /** Returns the alpha pair (null if there is none). */
    public AlphaPair getAlphaPair() {
        return alphaPair;
    }

    /** Returns the members (read only). */
    public List<Lycanthrope> getMembers() {
        return Collections.unmodifiableList(members);
    }

    /** True if a litter was born during the current mating season. */
    public boolean hasGivenBirth() {
        return hasGivenBirth;
    }

    /** Sets whether a litter was born during the current mating season. */
    public void setHasGivenBirth(boolean value) {
        hasGivenBirth = value;
    }

    private GameRandom random() {
        return enclosure.getVillage().getRandom();
    }

    private void log(String message) {
        enclosure.getVillage().log(message);
    }

    /** Describes the pack in one line. */
    public String describe() {
        return "Pack #" + id + " [" + members.size() + " lycanthropes, "
                + (alphaPair == null ? "no alpha pair" : alphaPair.describe()) + "]";
    }

    /** Describes every member, sorted by rank. */
    public String describeMembers() {
        StringBuilder text = new StringBuilder();
        for (Lycanthrope member : Sorting.mergeSort(members, Comparator.comparing(Lycanthrope::getRank))) {
            text.append("   ").append(member.describe()).append(System.lineSeparator());
        }
        return text.toString();
    }

   
    /** Adds a lycanthrope present in the enclosure to the pack. */
    public void addMember(Lycanthrope lycanthrope) {
        if (lycanthrope.getLocation() != enclosure) {
            throw new IllegalArgumentException(lycanthrope.getName() + " is not in " + enclosure.getName());
        }
        members.add(lycanthrope);
        lycanthrope.setPack(this);
    }

    /** Removes a member: it becomes a loner without rank. */
    public void removeMember(Lycanthrope lycanthrope) {
        if (members.remove(lycanthrope)) {
            lycanthrope.setPack(null);
            lycanthrope.setRank(null);
            lycanthrope.setDominationFactor(0);
        }
    }

    /**
     * Creates a new hierarchy: the best lycanthropes get the highest ranks (three per rank, from beta),
     * then the alpha pair is chosen and the omegas are declared.
     */
    public void createHierarchy(Collection<Lycanthrope> lycanthropes) {
        for (Lycanthrope lycanthrope : lycanthropes) {
            addMember(lycanthrope);
            lycanthrope.setDominationFactor(0);
        }
        List<Lycanthrope> sorted = Sorting.mergeSort(members, Comparator.comparingDouble(Lycanthrope::level).reversed());
        for (int i = 0; i < sorted.size(); i++) {
            sorted.get(i).setRank(Rank.values()[Math.min(1 + i / 3, Rank.PSI.ordinal())]);
        }
        alphaPair = null;
        Lycanthrope alphaMale = strongestAdultMale();
        if (alphaMale != null) {
            formAlphaPair(alphaMale);
        }
        declareOmegas();
    }

    private Lycanthrope strongestAdultMale() {
        Lycanthrope best = null;
        for (Lycanthrope member : members) {
            if (member.getGender() == Gender.MALE && member.isAdult()
                    && (best == null || member.getStrength() > best.getStrength())) {
                best = member;
            }
        }
        return best;
    }

    private Lycanthrope bestAdultFemale() {
        Lycanthrope best = null;
        for (Lycanthrope member : members) {
            if (member.getGender() == Gender.FEMALE && member.isAdult()
                    && (best == null || member.level() > best.level())) {
                best = member;
            }
        }
        return best;
    }

    /**
     * Forms an alpha pair around a male; the female is the adult female of highest level.
     * The previous pair is dethroned: a dethroned female takes the rank of her former mate.
     */
    public void formAlphaPair(Lycanthrope alphaMale) {
        Lycanthrope oldMale = alphaPair == null ? null : alphaPair.male();
        Lycanthrope oldFemale = alphaPair == null ? null : alphaPair.female();
        Lycanthrope female = bestAdultFemale();
        if (female == null) {
            alphaPair = null;
            return;
        }
        alphaMale.setRank(Rank.ALPHA);
        female.setRank(Rank.ALPHA);
        Rank dethronedRank = Rank.BETA;
        if (oldMale != null && oldMale != alphaMale && oldMale.getPack() == this && oldMale.getRank() != Rank.ALPHA) {
            dethronedRank = oldMale.getRank();
        }
        for (Lycanthrope member : members) {
            if (member.getRank() == Rank.ALPHA && member != alphaMale && member != female) {
                member.setRank(member == oldFemale ? dethronedRank : Rank.BETA);
            }
        }
        alphaPair = new AlphaPair(alphaMale, female);
        log("New alpha pair in pack #" + id + ": " + alphaMale.getName() + " & " + female.getName());
    }

    /** Rebuilds the alpha pair if one of its members left or is no longer an adult. */
    public void checkAlphaPair() {
        boolean valid = alphaPair != null && alphaPair.male().getPack() == this && alphaPair.male().isAdult()
                && alphaPair.female().getPack() == this && alphaPair.female().isAdult();
        if (valid) {
            return;
        }
        boolean maleStillThere = alphaPair != null && alphaPair.male().getPack() == this && alphaPair.male().isAdult();
        Lycanthrope male = maleStillThere ? alphaPair.male() : strongestAdultMale();
        if (male == null) {
            alphaPair = null;
        } else {
            formAlphaPair(male);
        }
    }



    /**
     * The attacker tries to dominate the target. It only tries if it is not young, thinks the target
     * is weaker or equal, and the target is not the alpha female; only adult males challenge the alpha male.
     *
     * @return true if the domination succeeded
     */
    public boolean tryDominate(Lycanthrope attacker, Lycanthrope target) {
        if (attacker == target || attacker.getPack() != this || target.getPack() != this) {
            return false;
        }
        boolean alphaMale = target.getGender() == Gender.MALE && target.getRank() == Rank.ALPHA;
        boolean alphaFemale = target.getGender() == Gender.FEMALE && target.getRank() == Rank.ALPHA;
        if (attacker.isYoung() || alphaFemale || !attacker.thinksWeakerOrEqual(target)) {
            return false;
        }
        if (alphaMale && !(attacker.getGender() == Gender.MALE && attacker.isAdult())) {
            return false;
        }

        attacker.howl(new DominationHowl(attacker, target));
        if (target.isOmega() || attacker.level() > target.level()) {
            if (target.isOmega()) {
                attacker.howl(new AggressionHowl(attacker, target));
            } else {
                target.howl(new SubmissionHowl(target, attacker));
            }
            attacker.setDominationFactor(attacker.getDominationFactor() + 1);
            target.setDominationFactor(target.getDominationFactor() - 1);
            if (target.getRank().dominates(attacker.getRank())) {   // they swap their ranks
                Rank rank = attacker.getRank();
                attacker.setRank(target.getRank());
                target.setRank(rank);
            }
            if (alphaMale) {
                formAlphaPair(attacker);
            }
            return true;
        }
        target.howl(new AggressionHowl(target, attacker));
        attacker.setDominationFactor(attacker.getDominationFactor() - 1);
        if (alphaMale && random().chance(0.5)) {
            attacker.leavePack();   // the unlucky challenger disperses
        }
        return false;
    }

    private int countWithRank(Gender gender, Rank rank) {
        int count = 0;
        for (Lycanthrope member : members) {
            if (member.getGender() == gender && member.getRank() == rank) {
                count++;
            }
        }
        return count;
    }

    /**
     * Makes lycanthropes whose domination factor is under -3 lose one rank, unless they are the last
     * of their gender to have this rank (alpha and omega never change this way).
     */
    public void decreaseRanks() {
        for (Lycanthrope member : members) {
            Rank rank = member.getRank();
            boolean canLose = rank != Rank.ALPHA && rank != Rank.OMEGA && rank != Rank.PSI;
            if (canLose && member.getDominationFactor() < -3 && countWithRank(member.getGender(), rank) > 1) {
                member.setRank(rank.next());
                member.setDominationFactor(0);
                log(member.getName() + " loses a rank: " + rank.getSymbol() + " -> " + member.getRank().getSymbol());
            }
        }
    }

    /** Declares omega the adults (outside the alpha pair) whose strength is under 70 % of the adults' average. */
    public void declareOmegas() {
        int total = 0;
        int adults = 0;
        for (Lycanthrope member : members) {
            if (member.isAdult()) {
                total += member.getStrength();
                adults++;
            }
        }
        for (Lycanthrope member : members) {
            if (member.isAdult() && member.getRank() != Rank.ALPHA && member.getStrength() < 0.7 * total / adults) {
                member.setRank(Rank.OMEGA);
            }
        }
    }

    /** One natural evolution of the hierarchy (done once a day). */
    public void evolve() {
        for (int i = 0; i < Math.max(1, members.size() / 2) && members.size() > 1; i++) {
            tryDominate(random().pick(members), random().pick(members));
        }
        for (Lycanthrope member : new ArrayList<>(members)) {
            member.relaxDominationFactor();
            if (member.isOmega() && random().chance(0.03)) {
                member.leavePack();   // sometimes an omega disperses
            }
        }
        decreaseRanks();
        declareOmegas();
        checkAlphaPair();
    }



    private boolean hasRank(Rank rank) {
        for (Lycanthrope member : members) {
            if (member.getRank() == rank) {
                return true;
            }
        }
        return false;
    }

    /**
     * The alpha pair reproduces. The pups are gamma (beta if the pack has no beta yet) and are placed
     * in the enclosure while there is room.
     *
     * @return the pups added to the pack
     * @throws NoAlphaPairException if the pack has no alpha pair
     */
    public List<Lycanthrope> reproduce() throws NoAlphaPairException {
        hasGivenBirth = true;
        if (alphaPair == null) {
            throw new NoAlphaPairException("pack #" + id + " has no alpha pair");
        }
        int room = enclosure.getCapacity() - enclosure.getOccupantCount();
        Rank rank = hasRank(Rank.BETA) ? Rank.GAMMA : Rank.BETA;
        List<Lycanthrope> added = new ArrayList<>();
        for (Lycanthrope pup : alphaPair.reproduce(enclosure.getVillage().getFactory(), room)) {
            try {
                enclosure.getVillage().addCharacter(pup, enclosure);
            } catch (VillageException e) {
                break;   // the village is full: no more pups
            }
            addMember(pup);
            pup.setRank(rank);
            added.add(pup);
        }
        log(added.size() + " pup(s) born in pack #" + id + ".");
        return added;
    }
}
