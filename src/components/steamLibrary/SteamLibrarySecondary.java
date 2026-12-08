package components.steamLibrary;

import components.map.Map;

/**
 * Layered implementations of secondary methods for {@code SteamLibrarySecondary}.
 */
public abstract class SteamLibrarySecondary implements SteamLibrary {

    /*
    * Public members ---------------------------------------------------------
    */

    /*
    * Common methods (from Object) -------------------------------------------
    */

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SteamLibrary)) {
            return false;
        }

        SteamLibrary other = (SteamLibrary) obj;

        if (this.size() != other.size()) {
            return false;
        }

        SteamLibrary temp = this.newInstance();
        boolean equal = true;
        while (this.size() > 0 && equal) {
            Map.Pair<String, Integer> game = this.removeAny();

            if (!other.contains(game.key())) { //if it doesnt contain
                equal = false;
            } else if (other.playtime(game.key()) != game.value()) {
                equal = false;
            }
            //restore
            temp.addGame(game.key());
            temp.addPlaytime(game.key(), game.value());
        }
        this.transferFrom(temp);
        return equal;
    }


    @Override
    public String toString() {
        String result = "{";
        SteamLibrary temp = this.newInstance();

        while (this.size() > 0) {
            Map.Pair<String, Integer> game = this.removeAny();
            result += "(" + game.key() + ", " + game.value() + ")"; //builds map rep

            if (this.size() > 0) { //another check to add a comma
                result += ", ";
            }
            temp.addGame(game.key());
            temp.addPlaytime(game.key(), game.value());
        }
        this.transferFrom(temp);
        return result + "}";
    }

    /*
     * Secondary Methods
    */

    @Override
    public int totalPlaytime() {
        int total = 0;
        SteamLibrary temp = this.newInstance();
        while (this.size() > 0) {
            Map.Pair<String, Integer> game = this.removeAny();
            total += game.value();
            temp.addGame(game.key());
            temp.addPlaytime(game.key(), game.value());
        }
        this.transferFrom(temp);
        return total;
    }

    @Override
        public String mostPlayed() {
            assert this.size() > 0 : "Violation of: this /= {}";

            String playedMost = "";
            int playedMinutes = 0;
            SteamLibrary temp = this.newInstance();

            while (this.size() > 0) {
                Map.Pair<String, Integer> game = this.removeAny();
                if (game.value() > playedMinutes) { //finding max gameTime
                    playedMinutes = game.value();
                    playedMost = game.key();
                }
                temp.addGame(game.key()); //restoring
                temp.addPlaytime(game.key(), game.value());
            }
            this.transferFrom(temp);
            return playedMost;
        }


    @Override
    public void merge(SteamLibrary other) {
        assert other != null : "Violation of: other is not null";
        assert other != this : "Violation of: other is not this";
        //if the current library already contains game,
        // add the other playtime to its existing playtime

        while (other.size() > 0) {
            Map.Pair<String, Integer> game = other.removeAny();
            if (this.contains(game.key())) {
                this.addPlaytime(game.key(), game.value());
            } else {
                this.addGame(game.key());
                this.addPlaytime(game.key(), game.value());
            }
        }
    }
}
