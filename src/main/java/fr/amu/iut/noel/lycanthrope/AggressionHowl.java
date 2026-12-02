package fr.amu.iut.noel.lycanthrope;

import java.util.Objects;

/**
 * Howl expressing aggressiveness, in answer to a domination howl or towards an omega.
 */
public class AggressionHowl implements Howl {

    private final Werewolf emitter;
    private final Werewolf target;

    /**
     * Creates an aggression howl.
     *
     * @param emitter the werewolf howling
     * @param target  the werewolf the howl is aimed at
     */
    public AggressionHowl(Werewolf emitter, Werewolf target) {
        this.emitter = emitter;
        this.target = target;
    }

    @Override
    public Werewolf emitter() {
        return emitter;
    }

    public Werewolf target() {
        return target;
    }

    @Override
    public String describe() {
        return emitter.getName() + " howls: aggression towards " + target.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AggressionHowl other)){
            return false;
        }
        return Objects.equals(emitter, other.emitter) && Objects.equals(target, other.target);
    }

    @Override
    public int hashCode() {
        return Objects.hash(emitter, target);
    }

    @Override
    public String toString() {
        return "AggressionHowl[emitter=" + emitter + ", target=" + target + "]";
    }
}
home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/PackHowl.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/PackHowl.java:40:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/PackHowl.java:41:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/Howl.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/AlphaPair.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/DefaultLevelStrategy.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/LevelStrategy.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/Pack.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/SubmissionHowl.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/SubmissionHowl.java:40:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/SubmissionHowl.java:41:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/DominationHowl.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/DominationHowl.java:40:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/DominationHowl.java:41:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/Werewolf.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/Werewolf.java:139:52: Must have at least one statement. [EmptyBlock]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/Werewolf.java:141:52: Must have at least one statement. [EmptyBlock]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/Werewolf.java:143:52: Must have at least one statement. [EmptyBlock]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/Werewolf.java:175:41: Must have at least one statement. [EmptyBlock]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/AggressionHowl.java:1: File does not end with a newline. [NewlineAtEndOfFile]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/AggressionHowl.java:40:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /home/runner/work/santa-village-simulation/santa-village-simulation/src/main/java/fr/amu/iut/noel/lycanthrope/AggressionHowl.java:41:9: 'if' construct must use '{}'s. [NeedBraces]
