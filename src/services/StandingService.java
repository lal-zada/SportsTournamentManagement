package services;

import models.Standing;
import java.util.ArrayList;

public class StandingService {

    private ArrayList<Standing> standings;

    public StandingService() {
        standings = new ArrayList<>();
    }

    public void addStanding(Standing standing) {
        if (standing != null) {
            standings.add(standing);
        }
    }

    public ArrayList<Standing> getAllStandings() {
        return new ArrayList<>(standings);
    }

    public int getTotalTeams() {
        return standings.size();
    }
}
