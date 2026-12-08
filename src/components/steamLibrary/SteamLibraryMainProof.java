package components.steamLibrary;

public class SteamLibraryMainProof {
/**
     * Private constructor so this utility class cannot be instantiated.
     */
    private SteamLibraryMainProof() {
    }

    /**
     * Main method.
     *
     **/


    //SteamLibrary myLibrary = new SteamLibrary1(); ??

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
    }
}