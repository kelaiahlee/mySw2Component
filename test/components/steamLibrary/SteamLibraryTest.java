package components.steamLibrary;
import org.junit.Test;

import components.map.Map;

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

    /**
    * Tests addGame on an empty library.
    */
    @Test
    public final void testAddGameToEmpty() {
        /*
        *  set up variables
        */
        SteamLibrary lib = this.constructorTest();
        /*
        *  call method under test
        */
        lib.addGame("Portal");

        assertEquals(1, lib.size());
        assertTrue(lib.contains("Portal"));
        assertEquals(0, lib.playtime("Portal"));
    }

    /**
     * Tests addGame adding several games.
    */
    @Test
    public final void testAddGameMultiple() {
        /*
        *  set up variables
        */
        SteamLibrary lib = this.constructorTest();
        final int three = 3;
        /*
        *  call method under test
        */
        lib.addGame("Celeste");
        lib.addGame("Hades");
        lib.addGame("Stardew");

        assertEquals(three, lib.size());
        assertTrue(lib.contains("Stardew"));
        assertTrue(lib.contains("Celeste"));
        assertTrue(lib.contains("Hades"));
    }



    /*
    * removeGame
    */

    /**
     * Tests removeGame leaving the library empty.
     */
    @Test
    public final void testRemoveGameToEmpty() {
        /*
        *  set up variables
        */
        final int onehun = 100;
        SteamLibrary lib = this.createFromArgs(new String[] { "Portal" },
                new int[] { onehun });
        /*
        *  call method under test
        */
        lib.removeGame("Portal");
        assertEquals(0, lib.size());
        assertFalse(lib.contains("Portal"));
    }

    /**
    * Tests removeGame when other games remain.
    */
    @Test
    public final void testRemoveGameLeavingOthers() {
        /*
        *  set up variables
        */
        final int onehun = 100;
        final int twohun = 200;
        final int threehun = 300;

        SteamLibrary lib = this.createFromArgs(
                new String[] { "Portal", "Celeste", "Hades" },
                new int[] { onehun, twohun, threehun });
        /*
        *  call method under test
        */
        lib.removeGame("Celeste");

        assertEquals(2, lib.size());
        assertFalse(lib.contains("Celeste"));
        assertTrue(lib.contains("Portal"));
        assertTrue(lib.contains("Hades"));
    }

    /*
    * addPlayTime
    */

    /**
     * Tests addPlaytime adding to a game that currently has zero playtime.
     */
    @Test
    public final void testAddPlaytimeFromZero() {
        /*
        *  set up variables
        */
        final int ninty = 90;
        SteamLibrary lib = this.createFromArgs(new String[] { "Elden Ring" },
                new int[] { 0 });
        /*
        *  call method under test
        */
        lib.addPlaytime("Elden Ring", ninty);
        assertEquals(ninty, lib.playtime("Elden Ring"));
    }

    /**
     * Tests addPlaytime accumulating across multiple calls.
     */
    @Test
    public final void testAddPlaytimeAccumulates() {
        /*
        *  set up variables
        */
        final int fifty = 50;
        final int twenfive = 25;
        final int onehun = 100;
        SteamLibrary lib = this.createFromArgs(new String[] { "Lego Batman" },
                new int[] { fifty});
        /*
        *  call method under test
        */
        lib.addPlaytime("Lego Batman", twenfive);
        lib.addPlaytime("Lego Batman", twenfive);
        assertEquals(onehun, lib.playtime("Lego Batman"));
    }

    /**
     * Tests addPlaytime of zero minutes does not change playtime.
     */
    @Test
    public final void testAddPlaytimeZero() {
        /*
        *  set up variables
        */
       final int sixty = 60;
        SteamLibrary lib = this.createFromArgs(new String[] { "Warframe" },
                new int[] { sixty });
        /*
        *  call method under test
        */
        lib.addPlaytime("Warframe", 0);
        assertEquals(sixty, lib.playtime("Warframe"));
    }



    /*
     * playTime
     */

    /**
     * Tests playtime reports zero for a freshly added game.
     */
    @Test
    public final void testPlaytimeZero() {
        /*
        *  set up variables
        */
        SteamLibrary lib = this.createFromArgs(new String[] { "Ghost Of Tsushima" },
                new int[] { 0 });
        /*
        *  call method under test
        */
        assertEquals(0, lib.playtime("Ghost Of Tsushima"));
    }

    /**
     * Tests playtime reports the correct nonzero value.
     */
    @Test
    public final void testPlaytimeNonzero() {
        /*
        *  set up variables
        */
       final int onetwohun = 1200;
       final int fourfive = 45;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "Horizon Zero Dawn", "Celeste" },
                 new int[] { onetwohun, fourfive});
        /*
        *  call method under test
        */
        assertEquals(onetwohun, lib.playtime("Horizon Zero Dawn"));
        assertEquals(fourfive, lib.playtime("Celeste"));
    }



    /*
    * contains
    */

    /**
     * Tests contains is false on an empty library.
     */
    @Test
    public final void testContainsEmpty() {
        /*
        *  set up variables
        */
        SteamLibrary lib = this.constructorTest();
        assertEquals(false, lib.contains("Pragmata"));
    }

    /**
     * Tests contains is true for a present game and false for an absent one.
     */
    @Test
    public final void testContainsPresentAndAbsent() {
        /*
        *  set up variables
        */
        final int tenthou = 10000;
        SteamLibrary lib = this.createFromArgs(new String[] { "Pragmata" },
                new int[] { tenthou });
        /*
        *  call method under test
        */
        assertTrue(lib.contains("Pragmata"));
        assertFalse(lib.contains("Mario"));
    }



    /*
    * size
    */

    /**
     * Tests size is zero on an empty library.
     */
    @Test
    public final void testSizeEmpty() {
        /*
        *  set up variables
        */
        SteamLibrary lib = this.constructorTest();
        /*
        *  call method under test
        */
        assertEquals(0, lib.size());
    }

    /**
     * Tests size reports the number of games.
     */
    @Test
    public final void testSizeNonempty() {
        /*
        *  set up variables
        */
        final int twohun = 200;
        final int size = 3;
        final int ninthou = 9000;
        final int thirtyy = 300;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "RD2", "MousePI", "Hades" },
                new int[] { ninthou, twohun, thirtyy });
        /*
        *  call method under test
        */
        assertEquals(size, lib.size());
    }


    /*
    * removeAny
    */
    /**
     * Tests removeAny from a single-element library.
     */
    @Test
    public final void testRemoveAnySingle() {
        /*
        *  set up variables
        */
        final int yoTime = 7500;
        SteamLibrary lib = this.createFromArgs(new String[] { "Yotei" },
                new int[] { yoTime });
        /*
        *  call method under test
        */
        Map.Pair<String, Integer> removed = lib.removeAny();

        assertEquals("Yotei", removed.key());
        assertEquals(Integer.valueOf(yoTime), removed.value());
        assertEquals(0, lib.size());
        assertFalse(lib.contains("Yotei"));
    }

    /**
     * Tests removeAny from a multi-element library returns a valid member and
     * shrinks the library by one.
     */
    @Test
    public final void testRemoveAnyMultiple() {
        /*
        *  set up variables
        */
        final int numS = 4000;
        final int numF = 12280;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "Silent hill f", "Fatal Frame" }, new int[] { numS, numF});
        /*
        *  call method under test
        */
        Map.Pair<String, Integer> removed = lib.removeAny();
        String key = removed.key();

        assertTrue(key.equals("Silent hill f") || key.equals("Fatal Frame"));
        if (key.equals("Silent hill f")) {
            assertEquals(Integer.valueOf(numS), removed.value());
        } else {
            assertEquals(Integer.valueOf(numF), removed.value());
        }

        assertEquals(1, lib.size());
        assertFalse(lib.contains(key));
    }


    /*
    * Standard method tests
    */


    /*
    * clear
    */

    /**
    * Tests clear empties a nonempty library.
    */
    @Test
    public final void testClearNonempty() {
        /*
        *  set up variables
        */
        final int tombTime = 7644;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "Horizon Zero Dawn", "Tomb Raider" },
                 new int[] { 0, tombTime });
        /*
        *  call method under test
        */
        lib.clear();
        assertEquals(0, lib.size());
        assertFalse(lib.contains("Portal"));
        assertFalse(lib.contains("Celeste"));
    }

    /**
     * Tests clear on an already empty library.
     */
    @Test
    public final void testClearEmpty() {
        /*
        *  set up variables
        */
        SteamLibrary lib = this.constructorTest();
        /*
        *  call method under test
        */
        lib.clear();
        assertEquals(0, lib.size());
    }



    /*
    * transferFrom
    */

    /**
     * Tests transferFrom moves the value and clears the source.
     */
    @Test
    public final void testTransferFrom() {
        /*
        *  set up variables
        */
        SteamLibrary dest = this.constructorTest();
        final int reTime = 9000;
        final int refive = 9000;
        SteamLibrary source = this.createFromArgs(
                new String[] { "Re4", "Re5" }, new int[] { reTime, refive });
        /*
        *  call method under test
        */
        dest.transferFrom(source);
        assertEquals(0, source.size());
        //Destination now source
        assertEquals(2, dest.size());
        assertEquals(reTime, dest.playtime("Re4"));
        assertEquals(refive, dest.playtime("Re5"));
    }

    /*
    * newInstance?
    */

    /**
    * Tests newInstance returns an empty library and does not modify the
    * original.
    */
    @Test
    public final void testNewInstance() {
        /*
        *  set up variables
        */
        final int onehun = 100;
        SteamLibrary lib = this.createFromArgs(new String[] { "Final Fantasy Rebirth" },
                new int[] { onehun });
        /*
        *  call method under test
        */
        SteamLibrary fresh = lib.newInstance();

        assertEquals(0, fresh.size());
        assertEquals(1, lib.size());
        assertEquals(onehun, lib.playtime("Final Fantasy Rebirth"));
    }


    /*
    * Secondary Methods
    */


    /*
    * mostPlayed
    */

    /**
     * Tests mostPlayed on a single-game library.
     */
    @Test
    public final void testMostPlayedSingle() {
        /*
        *  set up variables
        */
       final int fourhun = 400;
        SteamLibrary lib = this.createFromArgs(new String[] { "Disney Enchanted World" },
                new int[] { fourhun });
        /*
        *  call method under test
        */
        assertEquals("Disney Enchanted World", lib.mostPlayed());
    }

    /**
     * Tests mostPlayed picks the clear maximum and leaves the library
     * unchanged.
     */
    @Test
    public final void testMostPlayedClearMax() {
        /*
        *  set up variables
        */
        final int godTime = 34999;
        final int batmanTime = 6713;
        final int holTime = 5000;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "God of War Ragnorak", "Batman Arkham Knight",
                 "Hollow Knight" },
                new int[] { godTime, batmanTime, holTime });
        /*
        *  call method under test
        */
        assertEquals("God of War Ragnorak", lib.mostPlayed());
    }

    /*
    * totalPlaytime
    */


    /**
     * Tests totalPlaytime on an empty library is zero.
     */
    @Test
    public final void testTotalPlaytimeEmpty() {
        /*
        *  set up variables
        */
        SteamLibrary lib = this.constructorTest();
        /*
        *  call method under test
        */
        assertEquals(0, lib.totalPlaytime());
    }

    /**
     * Tests totalPlaytime sums every game's playtime, and leaves the library
     * unchanged.
     */
    @Test
    public final void testTotalPlaytimeNonempty() {
        /*
        *  set up variables
        */
        final int onet = 10000;
        final int twohun = 200;
        final int threehun = 300;
        final int total = 10500;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "Warframe", "Cyberpunk", "Stray" },
                new int[] { onet, twohun, threehun });
        /*
        *  call method under test
        */
        assertEquals(total, lib.totalPlaytime());
    }

    /**
     * Tests totalPlaytime on a larger library.
     */
    @Test
    public final void testTotalPlaytimeLarge() {
        /*
        *  set up variables
        */
        final int gameTime = 19000;
        final int total = gameTime * 6;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "A", "B", "C", "D", "E", "F" },
                new int[] { gameTime, gameTime, gameTime, gameTime, gameTime, gameTime});
        /*
        *  call method under test
        */
        assertEquals(total, lib.totalPlaytime());
    }

    /*
    * merge
    */

    /**
     * Tests merge of a library with disjoint games into another.
     */
    @Test
    public final void testMergeDisjoint() {
        /*
        * Set up variables
        */
        final int balTime = 7342;
        final int starrTime = 3600;
        SteamLibrary dest = this.createFromArgs(
                new String[] { "Baldur's Gate 3" },
                new int[] { balTime });
        SteamLibrary other = this.createFromArgs(
                new String[] { "Stardew Valley" },
                new int[] { starrTime});

        /*
        * Call method under test
        */
        dest.merge(other);

        assertEquals(2, dest.size());
        assertEquals(balTime, dest.playtime("Baldur's Gate 3"));
        assertEquals(starrTime, dest.playtime("Stardew Valley"));
        assertEquals(0, other.size());
    }

    /**
     * Tests merge sums playtime for games present in both libraries.
     */
    @Test
    public final void testMergeOverlapping() {
        /*
        * Set up variables
         */
        final int eldTime = 6000;
        final int eldTimeTwo = 300;
        final int cybTime = 5430;
        final int terTime = 4800;
        final int size = 3;
        final int combinedTime = 6300;
        SteamLibrary dest = this.createFromArgs(
                new String[] { "Elden Ring", "Terraria" },
                new int[] { eldTime, terTime });
        SteamLibrary other = this.createFromArgs(
                new String[] { "Elden Ring", "Cyberpunk 2077" },
                new int[] { eldTimeTwo, cybTime });

        /*
        * Call method under test
        */
        dest.merge(other);


        assertEquals(size, dest.size());
        assertEquals(combinedTime, dest.playtime("Elden Ring"));
        assertEquals(terTime, dest.playtime("Terraria"));
        assertEquals(cybTime, dest.playtime("Cyberpunk 2077"));
        assertEquals(0, other.size());
    }

    /**
     * Tests merge of an empty library leaves the destination unchanged.
     */
    @Test
    public final void testMergeEmptyOther() {
        /*
         *  Set up variables
         */
        final int playtime = 8400;
        SteamLibrary dest = this.createFromArgs(
                new String[] { "Red Dead Redemption 2" },
                new int[] { playtime });
        SteamLibrary other = this.constructorTest();

        /*
        * Call method under test
        */
        dest.merge(other);


        assertEquals(1, dest.size());
        assertEquals(playtime, dest.playtime("Red Dead Redemption 2"));
        assertEquals(0, other.size());
    }

    /**
     * Tests merge of two empty libraries yields an empty library.
     */
    @Test
    public final void testMergeBothEmpty() {
        /*
        * Set up variables
        */
        SteamLibrary dest = this.constructorTest();
        SteamLibrary other = this.constructorTest();

        /*
        * Call method under test
        */
        dest.merge(other);

        assertEquals(0, dest.size());
        assertEquals(0, other.size());
    }

    /*
    * toString
    */


    /**
    * Tests toString on an empty library and that it leaves the library
    * unchanged.
    */
    @Test
    public final void testToStringEmpty() {
        /*
        * Set up variables
        */
        SteamLibrary lib = this.constructorTest();

        /*
        * Call method under test
        */
        String result = lib.toString();


        assertEquals("{}", result);
        assertEquals(0, lib.size());
    }

    /**
     * Tests toString on a single-game library.
     */
    @Test
    public final void testToStringSingle() {
        /* Set up variables */
        final int time = 5430;
        SteamLibrary lib = this.createFromArgs(
                new String[] { "Hollow Knight" },
                new int[] { time});

        /* Call method under test */
        String result = lib.toString();

        /* Check if results match */
        assertEquals("{(Hollow Knight, 5430)}", result);
        assertEquals(1, lib.size());
        assertEquals(time, lib.playtime("Hollow Knight"));
    }

    /*
    * equals
    */


    /**
     * Tests equals is false when playtime differs.
     */
    @Test
    public final void testEqualsFalseDifferentPlaytime() {
        /*
        * Set up variables
        */
        SteamLibrary a = this.createFromArgs(
                new String[] { "Elden Ring" },
                new int[] { 2 });
        SteamLibrary b = this.createFromArgs(
                new String[] { "Elden Ring" },
                new int[] { 1 });

        /*
         * Call method under test
        */
        boolean result = a.equals(b);

        assertFalse(result);
    }

    /**
     * Tests equals is false when game sets differ.
     */
    @Test
    public final void testEqualsFalseDifferentGames() {
        /* Set up variables */
        final int time = 7200;
        SteamLibrary a = this.createFromArgs(
                new String[] { "Dead by Daylight" },
                new int[] { time });
        SteamLibrary b = this.createFromArgs(
                new String[] { "Counter-Strike 2" },
                new int[] { time });

        /*
        * call method under test
        */
        boolean result = a.equals(b);


        assertFalse(result);
    }

    /**
     * Tests equals is false when sizes differ.
     */
    @Test
    public final void testEqualsFalseDifferentSize() {
        /*
        * Set up variables
        */
       final int hade = 3000;
       final int hol = 2400;
        SteamLibrary a = this.createFromArgs(
                new String[] { "Hades", "Hollow Knight" },
                new int[] { hade, hol });
        SteamLibrary b = this.createFromArgs(
                new String[] { "Hades" },
                new int[] { hade });
        /*
        * Call method under test
        */
        boolean result = a.equals(b);

        assertFalse(result);
    }
}

