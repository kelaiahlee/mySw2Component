package components.steamLibrary;

import components.map.Map;

/**
 * Layered implementations of secondary methods for {@code NaturalNumber}.
 */
public abstract class SteamLibrarySecondary implements SteamLibrary {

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
                if (game.value() > playedMinutes) {
                    playedMinutes = game.value();
                    playedMost = game.key();
                }
                temp.addGame(game.key());
                temp.addPlaytime(game.key(), game.value());
            }
            this.transferFrom(temp);
            return playedMost;
        }
}
