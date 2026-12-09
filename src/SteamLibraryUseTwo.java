

import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.steamLibrary.SteamLibrary;
import components.steamLibrary.SteamLibrary1L;


/**
 * Proof-of-concept for {@code SteamLibrary}. It demonstrates the client
 * view by building libraries and exercising a range of kernel, secondary, and
 * {@code Object} methods across two different use cases. it is for the steam summer
 * sale, when the player buys three new games
 */
public final class SteamLibraryUseTwo {
/**
     * Private constructor so this utility class cannot be instantiated.
     */
    private SteamLibraryUseTwo() {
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
        int totalHours = totalMinutes / min;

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
