
package services;

import models.Match;
import java.util.ArrayList;

public class MatchService {

    private ArrayList<Match> matches;

    public MatchService() {
        matches = new ArrayList<>();
    }

    public void addMatch(Match match) {
        if (match != null) {
            matches.add(match);
        }
    }

    public ArrayList<Match> getAllMatches() {
        return new ArrayList<>(matches);
    }

    public int getTotalMatches() {
        return matches.size();
    }

    public boolean removeMatch(Match selectedMatch) {
        return matches.remove(selectedMatch);
    }
}
