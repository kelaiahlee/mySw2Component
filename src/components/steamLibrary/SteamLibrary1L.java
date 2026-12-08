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




    @Override
    public Pair<String, Integer> removeAny() {

    }

    @Override
    public void addGame(String title) {

    }

    @Override
    public void removeGame(String title) {

    }

    @Override
    public void addPlaytime(String title, int minutes) {

    }

    @Override
    public int playtime(String title) {

    }

    @Override
    public boolean contains(String title) {

    }

    @Override
    public int size() {

    }

    @Override
    public void clear() {

    }

    @Override
    public SteamLibrary newInstance() {

    }

   // @Override
   // do i need this??
    //public void transferFrom(SteamLibrary arg0) {
    //}
}

