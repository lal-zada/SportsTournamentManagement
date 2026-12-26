package models;

import java.util.ArrayList;

public class Team {

    private String teamName;
    private String sport;
    private ArrayList<Player> players;

    public Team(String teamName, String sport) {
        this.teamName = teamName;
        this.sport = sport;
        this.players = new ArrayList<>();
    }

    public String getTeamName() {
        return teamName;
    }

    public String getSport() {
        return sport;
    }

    public ArrayList<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public void addPlayer(Player player) {
        if (player != null) {
            players.add(player);
        }
    }

    public int getTotalPlayers() {
        return players.size();
    }
}