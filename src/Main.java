import models.*;
import services.MatchService;

public class Main {
    public static void main(String[] args) {

        MatchService service = new MatchService();

        Team team1 = new Team("Lahore Lions", "Football");
        Team team2 = new Team("Karachi Kings", "Football");
        Team team3 = new Team("Peshawar Panthers", "Football");

        Match match1 = new Match(
                team1, team2, "2027-02-10");

        Match match2 = new Match(
                team2, team3, "2027-02-12");

        service.addMatch(match1);
        service.addMatch(match2);

        System.out.println("Total Matches: " +
                service.getTotalMatches());

        for (Match match : service.getAllMatches()) {
            System.out.println(
                    match.getTeam1().getTeamName() +
                            " vs " +
                            match.getTeam2().getTeamName() +
                            " | Date: " +
                            match.getMatchDate() +
                            " | Status: " +
                            match.getStatus()
            );
        }
    }
}