package components.steamLibrary;

import components.map.Map.Pair;
import components.map.Map;
import components.map.Map1L;

/**
 * {@code SteamLibrary} represented as a {@code Map} using game titles and playtime.
 *
 * @convention <pre>
 * [all keys in $this.rep are non-null, distinct game titles]  and
 * [every value in $this.rep is >= 0]
 * </pre>
 * @correspondence <pre>
 * this = the set of games {(k, $this.rep.value(k)) : k is a key in $this.rep},
 *        where each key k is a game title and its mapped value is that game's
 *        playtime in minutes
 * </pre>
 * @author Kelaiah Evans
 */
public class SteamLibrary1L extends SteamLibrarySecondary{
    /*
     * Private members ---------------------------------------------------
     */

    /**
     * Representation: maps each game title to its playtime in minutes.
     */
    private Map<String, Integer> rep;

    /**
     * Creates and returns a fresh, empty representation.
     */
    private void createNewRep() {
        this.rep = new Map1L<String, Integer>();
    }

    /*
    * Constructors ------------------------------------------------------
    */

    /**
    * No-argument constructor.
    */
    public SteamLibrary1L() {
        this.createNewRep();
    }

    /*
    * Standard methods --------------------------------------------------
    */
   //note, reference list file


    /**
     * Checks whether the representation convention holds.
     *
     * @return true if the representation convention holds
     */
    private boolean conventionHolds() {
        boolean holds = this.rep != null;
        if (holds) {
            for (Map.Pair<String, Integer> game : this.rep) {
                if (game.key() == null || game.value() == null
                        || game.value() < 0) {
                    holds = false;
                }
            }
        }
        return holds;
    }

    @Override
    public final SteamLibrary newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
        assert this.conventionHolds();
    }

    @Override

    public void transferFrom(SteamLibrary source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof SteamLibrary1L : "";
        /*
         * This cast cannot fail since the assert above would have stopped
         * execution in that case.
         */
        SteamLibrary1L localSource = (SteamLibrary1L) source;
        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    /*
     * Kernal methods
     */
    @Override
    public Pair<String, Integer> removeAny() {
        assert this.rep.size() > 0 : "Violation of: this is not empty";
        return this.rep.removeAny();
    }

    @Override
    public void addGame(String title) {
        assert title != null : "Violation of: title is not null";
        assert !this.rep.hasKey(title) : "Violation of: title is not in this";
        this.rep.add(title, 0);
    }

    @Override
    public void removeGame(String title) {
        assert title != null : "Violation of: title is not null";
        assert this.rep.hasKey(title) : "Violation of: title is in this";
        this.rep.remove(title);
    }

    @Override
    public void addPlaytime(String title, int minutes) {
        assert title != null : "Violation of: title is not null";
        assert this.rep.hasKey(title) : "Violation of: title is in this";
        assert minutes >= 0 : "Violation of: minutes >= 0";

        int currentTime = this.rep.value(title);
        this.rep.replaceValue(title, currentTime + minutes);
    }

    @Override
    public int playtime(String title) {
        assert title != null : "Violation of: title is not null";
        assert this.rep.hasKey(title) : "Violation of: title is in this";
        return this.rep.value(title);
    }

    @Override
    public boolean contains(String title) {
        assert title != null : "Violation of: title is not null";
        return this.rep.hasKey(title);
    }

    @Override
    public int size() {
         return this.rep.size();
    }


}

