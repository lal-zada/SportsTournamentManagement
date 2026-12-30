
package services;

import models.Player;
import java.util.ArrayList;

public class PlayerService {

    private ArrayList<Player> players;

    public PlayerService() {
        players = new ArrayList<>();
    }

    public void addPlayer(Player player) {
        if (player != null) {
            players.add(player);
        }
    }

    public ArrayList<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }

    public int getTotalPlayers() {
        return players.size();
    }

    public boolean removePlayer(String playerName) {

        for (Player player : players) {

            if (player.getName().equalsIgnoreCase(playerName)) {
                players.remove(player);
                return true;
            }
        }

        return false;
    }
}
