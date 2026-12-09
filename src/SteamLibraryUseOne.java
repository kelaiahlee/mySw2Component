


import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.steamLibrary.SteamLibrary;
import components.steamLibrary.SteamLibrary1L;


/**
 * Proof-of-concept for {@code SteamLibrary}. It demonstrates the client
 * view by building libraries and exercising a range of kernel, secondary, and
 * {@code Object} methods across two different use cases. This is for a single player's
 *  game library and a play report
 **/

public final class SteamLibraryUseOne {
/**
     * Private constructor so this utility class cannot be instantiated.
     */
    private SteamLibraryUseOne() {
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguement
     **/
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        SteamLibrary myLibrary = new SteamLibrary1L();

        /*USE CASE ONE, a single player's game library and a play report*/


        //Add some games to the collection
        myLibrary.addGame("Final Fantasy 7 Rebirth");
        myLibrary.addGame("Stardew Valley");
        myLibrary.addGame("Resident Evil 2");
        myLibrary.addGame("Hollow Knight");

        //Log playtime as the player plays
        final int finaltime = 1200;
        final int stardewtime = 3000;
        final int re2time = 600;
        final int hollowtime = 1800;
        myLibrary.addPlaytime("Final Fantasy 7 Rebirth", finaltime);        // 20 hours
        myLibrary.addPlaytime("Stardew Valley", stardewtime); // 50 hours
        myLibrary.addPlaytime("Resident Evil 2", re2time);       // 10 hours
        myLibrary.addPlaytime("Hollow Knight", hollowtime);  // 30 hours

        //if player keeps grinding Stardew Valley
        final int addedTime = 600;
        myLibrary.addPlaytime("Stardew Valley", addedTime);  // +10 hours

        out.println("Games owned: " + myLibrary.size());
        out.println("Library: " + myLibrary);

        if (myLibrary.contains("Stardew Valley")) {
            out.println("Stardew Valley's playtime: " + myLibrary.playtime(
                "Stardew Valley"));
        }

        //Summary stats across the whole library
        out.println("Total playtime: " + myLibrary.totalPlaytime()
                + " minutes");
        out.println("Most played game: " + myLibrary.mostPlayed());

        //The player finishes and uninstalls a game
        myLibrary.removeGame("Resident Evil 2");
        out.println("After removing Resident Evil 2, games owned: "
                + myLibrary.size());
        out.println();
        out.println();
        out.println();
        out.close();
    }
}

