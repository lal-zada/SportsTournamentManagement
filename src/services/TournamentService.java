
package services;

import models.Tournament;
import java.util.ArrayList;

public class TournamentService {

    private ArrayList<Tournament> tournaments;

    public TournamentService() {
        tournaments = new ArrayList<>();
    }

    public void addTournament(Tournament tournament) {
        if (tournament != null) {
            tournaments.add(tournament);
        }
    }

    public ArrayList<Tournament> getAllTournaments() {
        return new ArrayList<>(tournaments);
    }

    public int getTotalTournaments() {
        return tournaments.size();
    }

    public boolean removeTournament(String tournamentName) {

        for (Tournament tournament : tournaments) {

            if (tournament.getTournamentName()
                    .equalsIgnoreCase(tournamentName)) {

                tournaments.remove(tournament);
                return true;
            }
        }

        return false;
    }

    public boolean updateTournamentStatus(
            String tournamentName, String newStatus) {

        for (Tournament tournament : tournaments) {

            if (tournament.getTournamentName()
                    .equalsIgnoreCase(tournamentName)) {

                tournament.setStatus(newStatus);
                return true;
            }
        }

        return false;
    }
}
