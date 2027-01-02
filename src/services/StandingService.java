
package services;

import models.Standing;
import models.Team;
import models.Match;

import java.util.ArrayList;

public class StandingService {

    public ArrayList<Standing> calculateStandings(
            TeamService teamService, MatchService matchService) {

        ArrayList<Standing> standings = new ArrayList<>();

        // Create a standing for every team
        for (Team team : teamService.getAllTeams()) {
            standings.add(new Standing(team));
        }

        // Check all matches
        for (Match match : matchService.getAllMatches()) {

            // Only completed matches will count
            if (match.getStatus().equals("Completed")) {

                Standing team1Standing = findStanding(
                        standings, match.getTeam1());

                Standing team2Standing = findStanding(
                        standings, match.getTeam2());

                if (team1Standing != null && team2Standing != null) {

                    if (match.getTeam1Score() > match.getTeam2Score()) {
                        team1Standing.recordWin();
                        team2Standing.recordLoss();
                    }
                    else if (match.getTeam2Score() > match.getTeam1Score()) {
                        team2Standing.recordWin();
                        team1Standing.recordLoss();
                    }
                    else {
                        team1Standing.recordDraw();
                        team2Standing.recordDraw();
                    }
                }
            }
        }

        // Sort teams by points (highest first)
        standings.sort((a, b) ->
                Integer.compare(b.getPoints(), a.getPoints()));

        return standings;
    }

    private Standing findStanding(
            ArrayList<Standing> standings, Team team) {

        for (Standing standing : standings) {
            if (standing.getTeam() == team) {
                return standing;
            }
        }

        return null;
    }
}
