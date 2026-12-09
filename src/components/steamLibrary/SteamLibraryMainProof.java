package components.steamLibrary;

import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;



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
     *      the command line arguement
     **/
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        SteamLibrary myLibrary = new SteamLibrary1L();


        //USE CASE ONE, a single player's game library and a play report


        //Add some games to the collection
        myLibrary.addGame("Final Fantasy 7 Rebirth");
        myLibrary.addGame("Stardew Valley");
        myLibrary.addGame("Resident Evil 2");
        myLibrary.addGame("Hollow Knight");

        //Log playtime as the player plays
        myLibrary.addPlaytime("Final Fantasy 7 Rebirth", 1200);        // 20 hours
        myLibrary.addPlaytime("Stardew Valley", 3000); // 50 hours
        myLibrary.addPlaytime("Resident Evil 2", 600);       // 10 hours
        myLibrary.addPlaytime("Hollow Knight", 1800);  // 30 hours

        //if player keeps grinding Stardew Valley
        myLibrary.addPlaytime("Stardew Valley", 600);  // +10 hours

        out.println("Games owned: " + myLibrary.size());
        out.println("Library: " + myLibrary);

        if (myLibrary.contains("Stardew Valley")) {
            out.println("Stardew Valley's playtime: " + myLibrary.playtime("Stardew")
                    + " minutes");
        }

        out.close();
    }
}