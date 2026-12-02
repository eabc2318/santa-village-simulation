package fr.amu.iut.noel.lycanthrope;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import fr.amu.iut.noel.building.Building;
import fr.amu.iut.noel.exception.BuildingFullException;
import fr.amu.iut.noel.exception.InvalidBuildingAccessException;
import fr.amu.iut.noel.exception.NoAlphaPairException;
import fr.amu.iut.noel.model.Gender;

/**
 * A pack of werewolves living in a building (at most one pack per building), with a strict
 * hierarchy led by an alpha pair.
 */
public class Pack {

    private static final AtomicInteger COUNTER = new AtomicInteger(0);

    private final int id = COUNTER.incrementAndGet();
    private final Building building;
    private final LevelStrategy levelStrategy;
    private final List<Werewolf> members = new ArrayList<>();
    private AlphaPair alphaPair;
    private boolean hasGivenBirth;   // a litter was born during the current mating season

    /** Creates an empty pack living in the building. */
    public Pack(Building building) {
        this(building, new DefaultLevelStrategy());
    }

    /** Creates an empty pack living in the building with a custom level strategy. */
    public Pack(Building building, LevelStrategy levelStrategy) {
        this.building = building;
        this.levelStrategy = levelStrategy;
    }

    /** Returns the building of the pack. */
    public Building getBuilding() {
        return building;
    }

    /** Returns the alpha pair (null if there is none). */
    public AlphaPair getAlphaPair() {
        return alphaPair;
    }

    /** Returns the members (read only). */
    public List<Werewolf> getMembers() {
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

    private void log(String message) {
        System.out.println("[Pack #" + id + "] " + message);
    }

    private Werewolf pickRandomMember() {
        int index = ThreadLocalRandom.current().nextInt(members.size());
        return members.get(index);
    }

    /** Describes the pack in one line. */
    public String describe() {
        return "Pack #" + id + " [" + members.size() + " werewolves, "
                + (alphaPair == null ? "no alpha pair" : alphaPair.describe()) + "]";
    }

    /** Describes every member, sorted by rank. */
    public String describeMembers() {
        List<Werewolf> sorted = new ArrayList<>(members);
        sorted.sort(Comparator.comparing(Werewolf::getRank, Comparator.nullsLast(Comparator.naturalOrder())));
        StringBuilder text = new StringBuilder();
        for (Werewolf member : sorted) {
            text.append("   ").append(member.describe()).append(System.lineSeparator());
        }
        return text.toString();
    }

    /** Adds a werewolf to the pack (and to the building if not already inside). */
    public void addMember(Werewolf werewolf) {
        if (!members.contains(werewolf)) {
            if (building != null && !building.getOccupants().contains(werewolf)) {
                try {
                    building.addOccupant(werewolf);
                } catch (BuildingFullException | InvalidBuildingAccessException e) {
                    throw new IllegalStateException("Cannot add " + werewolf.getName() + " to building: " + e.getMessage(), e);
                }
            }
            members.add(werewolf);
            werewolf.setPack(this);
        }
    }

    /** Removes a member: it becomes a loner without rank. */
    public void removeMember(Werewolf werewolf) {
        if (members.remove(werewolf)) {
            if (building != null) {
                building.removeOccupant(werewolf);
            }
            werewolf.setPack(null);
            werewolf.setRank(null);
            werewolf.setDominationFactor(0);
        }
    }

    /**
     * Creates a new hierarchy: the best werewolves get the highest ranks (three per rank, from beta),
     * then the alpha pair is chosen and the omegas are declared.
     */
    public void createHierarchy(Collection<Werewolf> werewolves) {
        for (Werewolf werewolf : werewolves) {
            addMember(werewolf);
            werewolf.setDominationFactor(0);
        }
        List<Werewolf> sorted = new ArrayList<>(members);
        sorted.sort(Comparator.comparingDouble(Werewolf::level).reversed());
        for (int i = 0; i < sorted.size(); i++) {
            sorted.get(i).setRank(Rank.values()[Math.min(1 + i / 3, Rank.PSI.ordinal())]);
        }
        alphaPair = null;
        Werewolf alphaMale = strongestAdultMale();
        if (alphaMale != null) {
            formAlphaPair(alphaMale);
        }
        declareOmegas();
    }

    private Werewolf strongestAdultMale() {
        Werewolf best = null;
        for (Werewolf member : members) {
            if (member.getGender() == Gender.MALE && member.isAdult()
                    && (best == null || member.getStrength() > best.getStrength())) {
                best = member;
            }
        }
        return best;
    }

    private Werewolf bestAdultFemale() {
        Werewolf best = null;
        for (Werewolf member : members) {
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
    public void formAlphaPair(Werewolf alphaMale) {
        Werewolf oldMale = alphaPair == null ? null : alphaPair.male();
        Werewolf oldFemale = alphaPair == null ? null : alphaPair.female();
        Werewolf female = bestAdultFemale();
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
        for (Werewolf member : members) {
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
        Werewolf male = maleStillThere ? alphaPair.male() : strongestAdultMale();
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
    public boolean tryDominate(Werewolf attacker, Werewolf target) {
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
            if (target.getRank() != null && attacker.getRank() != null && target.getRank().dominates(attacker.getRank())) {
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
        if (alphaMale && ThreadLocalRandom.current().nextDouble() < 0.5) {
            attacker.leavePack();   // the unlucky challenger disperses
        }
        return false;
    }

    private int countWithRank(Gender gender, Rank rank) {
        int count = 0;
        for (Werewolf member : members) {
            if (member.getGender() == gender && member.getRank() == rank) {
                count++;
            }
        }
        return count;
    }

    private static Rank lowerRank(Rank rank) {
        Rank[] values = Rank.values();
        int nextIndex = rank.ordinal() + 1;
        return nextIndex < values.length ? values[nextIndex] : rank;
    }

    /**
     * Makes werewolves whose domination factor is under -3 lose one rank, unless they are the last
     * of their gender to have this rank (alpha and omega never change this way).
     */
    public void decreaseRanks() {
        for (Werewolf member : members) {
            Rank rank = member.getRank();
            boolean canLose = rank != null && rank != Rank.ALPHA && rank != Rank.OMEGA && rank != Rank.PSI;
            if (canLose && member.getDominationFactor() < -3 && countWithRank(member.getGender(), rank) > 1) {
                member.setRank(lowerRank(rank));
                member.setDominationFactor(0);
                log(member.getName() + " loses a rank: " + rank.getSymbol() + " -> " + member.getRank().getSymbol());
            }
        }
    }

    /** Declares omega the adults (outside the alpha pair) whose strength is under 70 % of the adults' average. */
    public void declareOmegas() {
        int total = 0;
        int adults = 0;
        for (Werewolf member : members) {
            if (member.isAdult()) {
                total += member.getStrength();
                adults++;
            }
        }
        if (adults == 0) {
            return;
        }
        double threshold = 0.7 * total / adults;
        for (Werewolf member : members) {
            if (member.isAdult() && member.getRank() != Rank.ALPHA && member.getStrength() < threshold) {
                member.setRank(Rank.OMEGA);
            }
        }
    }

    /** One natural evolution of the hierarchy (done once a day). */
    public void evolve() {
        for (int i = 0; i < Math.max(1, members.size() / 2) && members.size() > 1; i++) {
            tryDominate(pickRandomMember(), pickRandomMember());
        }
        for (Werewolf member : new ArrayList<>(members)) {
            member.relaxDominationFactor();
            if (member.isOmega() && ThreadLocalRandom.current().nextDouble() < 0.03) {
                member.leavePack();   // sometimes an omega disperses
            }
        }
        decreaseRanks();
        declareOmegas();
        checkAlphaPair();
    }

    private boolean hasRank(Rank rank) {
        for (Werewolf member : members) {
            if (member.getRank() == rank) {
                return true;
            }
        }
        return false;
    }

    /**
     * The alpha pair reproduces. The pups are gamma (beta if the pack has no beta yet) and are placed
     * in the building while there is room.
     *
     * @return the pups added to the pack
     * @throws NoAlphaPairException if the pack has no alpha pair
     */
    public List<Werewolf> reproduce() throws NoAlphaPairException {
        hasGivenBirth = true;
        if (alphaPair == null) {
            throw new NoAlphaPairException("pack #" + id + " has no alpha pair");
        }
        int room = building != null ? Math.max(0, building.getCapacity() - building.getOccupantCount()) : Integer.MAX_VALUE;
        Rank rank = hasRank(Rank.BETA) ? Rank.GAMMA : Rank.BETA;
        List<Werewolf> added = new ArrayList<>();
        for (Werewolf pup : alphaPair.reproduce(levelStrategy, room)) {
            try {
                addMember(pup);
            } catch (IllegalStateException e) {
                break;   // the building is full: no more pups
            }
            pup.setRank(rank);
            added.add(pup);
        }
        log(added.size() + " pup(s) born in pack #" + id + ".");
        return added;
    }
}
