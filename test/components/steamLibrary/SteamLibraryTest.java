package components.steamLibrary;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * JUnit test fixture for {@code SteamLibrary}'s constructor and kernel,
 * Standard, and secondary methods.
 *
 * @author Kelaiah
 **/

public abstract class SteamLibraryTest {


    /**
     * Invokes the appropriate {@code SteamLibrary} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new library
     * @ensures constructorTest = {}
     */
    protected abstract SteamLibrary constructorTest();


    /**
     * creates and returns a {@code SteamLibrary} of the implementation
     * from arrays of titles and playtimes.
     *
     * @param titles
     *            the game titles to add
     * @param minutes
     *            the playtime for each corresponding title
     * @return a library containing the given games and playtimes
     * @requires <pre>
     * |titles| = |minutes|  and
     * [titles has no duplicates]  and
     * [every entry of minutes is >= 0]
     * </pre>
     * @ensures createFromArgs = the library of the given (title, minutes) pairs
     */
    private SteamLibrary createFromArgs(String[] titles, int[] minutes) {
        assert titles.length == minutes.length : ""
                + "Violation of: |titles| = |minutes|";
        SteamLibrary lib = this.constructorTest();
        for (int i = 0; i < titles.length; i++) {
            lib.addGame(titles[i]);
            if (minutes[i] > 0) {
                lib.addPlaytime(titles[i], minutes[i]);
            }
        }
        return lib;
    }

    /*
     * Constructor test
    */

    /**
     * Tests that the constructor produces an empty library.
     */
    @Test
    public final void testConstructorEmpty() {
        SteamLibrary lib = this.constructorTest();
        assertEquals(0, lib.size());
    }

    /*
    * Kernel method tests:
    */


    /*
    * addGame
    */


    /*
    * removeGame
    */

    /*
    * addPlaytime
    */

    /*
    * playTime
    */

    /*
    * contains
    */

    /*
    * size
    */

    /*
    * removeAny
    */



    /*
    * Standard method tests
    */


    /*
    * clear
    */

    /*
    * transferFrom
    */


    /*
    * newInstance?
    */


    /*
    * Secondary Methods
    */

    /*
    * mostPlayed
    */



    /*
    * merge
    */

    /*
    * toString
    */

    /*
    * equals
    */

}

