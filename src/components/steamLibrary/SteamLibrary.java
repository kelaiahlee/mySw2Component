package components.steamLibrary;

/**
 * {@code SteamLibraryKernel} enhanced with secondary methods.
 */
public interface SteamLibrary extends SteamLibraryKernel {

    /**
     * Reports the total playtime, in minutes, across all games in
     * {@code this}.
     *
     * @return the sum of the playtime of every game in {@code this}
     * @ensures totalPlaytime = sum of m for every (title, m) in this
     */
    int totalPlaytime();

    /**
     * Returns the title of the game with the greatest playtime in
     * {@code this}. If several games are tied for the greatest playtime, any
     * one of them may be returned.
     *
     * @return the title of a game with maximum playtime
     * @requires this /= {}
     * @ensures mostPlayed is in this
     */
    String mostPlayed();

    /**
     * Adds every game and its playtime from {@code other} into {@code this},
     * summing the playtime for any game present in both, and clears
     * {@code other}.
     *
     * @param other
     *            the library to merge into {@code this}
     * @updates this
     * @clears other
     * @ensures <pre>
     * DOMAIN(this) = DOMAIN(#this) union DOMAIN(#other) and
     * for all t in DOMAIN(this):
     *   playtime(this, t) is the sum of the playtimes of t
     *   in #this and #other, treating missing entries as 0
     * </pre>
     */
    void merge(SteamLibrary other);

}

