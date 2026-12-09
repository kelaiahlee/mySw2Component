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

