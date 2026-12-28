package services;

import models.Team;
import java.util.ArrayList;

public class TeamService {

    private ArrayList<Team> teams;

    public TeamService() {
        teams = new ArrayList<>();
    }

    public void addTeam(Team team) {
        if (team != null) {
            teams.add(team);
        }
    }

    public ArrayList<Team> getAllTeams() {
        return new ArrayList<>(teams);
    }

    public int getTotalTeams() {
        return teams.size();
    }
}