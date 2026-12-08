package components.steamLibrary;
import components.map.Map;
import components.standard.Standard;

/**
 * kernel interface for {@code SteamLibrary}, modeling a collection of
 * video games each with an associated playtime.
 *
 */
public interface SteamLibraryKernel extends Standard<SteamLibrary> {

    /**
     * Removes and returns a game from {@code this}, whose first component is
     * the title and whose second component is the games playtime in mins.
     *
     * @return a {@code Map.Pair} holding the removed game's title (key) and its
     *         playtime (value)
     * @updates this
     * @requires this is not empty
     * @ensures <pre>
     * removeAny.key was a game in #this with playtime removeAny.value and
     * this = #this with that game removed
     * </pre>
     */
    Map.Pair<String, Integer> removeAny();


    /**
     * Adds the game {@code title} to {@code this} with zero playtime.
     *
     * @param title
     *            the game to be added
     * @updates this
     * @requires title is not in DOMAIN(this)
     * @ensures this = #this + 1
     */
    void addGame(String title);

    /**
     * Removes the game {@code title} from {@code this}.
     *
     * @param title
     *            the game to be removed
     * @updates this
     * @requires title is in DOMAIN(this)
     * @ensures this = #this - 1
     */
    void removeGame(String title);

    /**
     * Adds {@code minutes} of playtime to the game {@code title} in
     * {@code this}.
     *
     * @param title
     *            the game to add playtime to
     * @param minutes
     *            the number of minutes to add
     * @updates this
     * @requires title is in DOMAIN(this) and minutes >= 0
     * @ensures <pre>
     * this = #this + minutes
     * </pre>
     */
    void addPlaytime(String title, int minutes);

    /**
     * Reports the playtime, in minutes, of the game {@code title} in
     * {@code this}.
     *
     * @param title
     *            the game whose playtime is reported
     * @return the playtime of {@code title}
     * @requires title is in DOMAIN(this)
     * @ensures playtime is in this
     */
    int playtime(String title);

    /**
     * Reports whether the game {@code title} is in {@code this}.
     *
     * @param title
     *            the game to look for
     * @return true iff {@code title} is in {@code this}
     * @ensures contains = (title is in this)
     */
    boolean contains(String title);

    /**
     * Reports the number of games in {@code this}.
     *
     * @return the number of games in {@code this}
     * @ensures size = |this|
     */
    int size();

}
