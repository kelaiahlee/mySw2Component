package components.steamLibrary;

import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;


/**
 * Proof-of-concept for {@code SteamLibrary}. It demonstrates the client
 * view by building libraries and exercising a range of kernel, secondary, and
 * {@code Object} methods across two different use cases.
 */
public final class SteamLibraryMainProof {
/**
     * Private constructor so this utility class cannot be instantiated.
     */
    private SteamLibraryMainProof() {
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
        final int percent = 100;
        final int min = 60;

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

        /*
         * USE CASE TWO, summer Sale hits and the player buys three new games
            they have not been played yet, so each one starts at zero
        */
        String[] saleHaul = { "Elden Ring", "Baldur's Gate 3", "nightOftheConsumers" };
        for (String game : saleHaul) {
            if (!myLibrary.contains(game)) {
                myLibrary.addGame(game);
            }
        }
        out.println("Bought " + saleHaul.length + " games on sale. Library now "
                + "has " + myLibrary.size() + " games.");

        //gaining time
        final int eldentime = 4200;
        final int baltime = 8900;
        final int nightOftheConsumersTime = 400;
        myLibrary.addPlaytime("Elden Ring", eldentime);
        myLibrary.addPlaytime("Baldur's Gate 3", baltime);
        myLibrary.addPlaytime("Night Of the Consumers", nightOftheConsumersTime);

        out.println("------ Your Year of games Review ------ :)");

        int totalMinutes = myLibrary.totalPlaytime();
        int totalHours = totalMinutes / 60;

        out.println("Games in library: " + myLibrary.size());
        out.println("Total time played: " + totalHours + " hours ("
                + totalMinutes + " minutes)");

        String topGame = myLibrary.mostPlayed();
        int topMinutes = myLibrary.playtime(topGame);

        //Percent of the year's playtime spent on the single top game.
        int topPercent = 0;
        if (totalMinutes > 0) {
            topPercent = (topMinutes * percent) / totalMinutes;
        }
        out.println("Your #1 game: " + topGame + " (" + (topMinutes / min)
                + " hours, " + topPercent + "% of your playtime)");



        out.close();
    }
}
