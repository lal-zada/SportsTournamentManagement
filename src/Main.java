import models.Player;
import models.Team;
import models.Match;

public class Main {

    public static void main(String[] args) {

        Player p1 = new Player(
                "Ali", 22, "03001234567",
                "Forward", 10
        );

        Player p2 = new Player(
                "Ahmed", 21, "03001234568",
                "Defender", 5
        );

        Team team1 = new Team("Lahore Lions", "Football");
        Team team2 = new Team("Karachi Kings", "Football");

        team1.addPlayer(p1);
        team2.addPlayer(p2);

        Match match = new Match(
                team1, team2, "2027-01-20"
        );

        System.out.println("Match: "
                + match.getTeam1().getTeamName()
                + " vs "
                + match.getTeam2().getTeamName());

        System.out.println("Date: " + match.getMatchDate());
        System.out.println("Status: " + match.getStatus());

        match.setResult(3, 1);

        System.out.println("\nMatch Result:");
        System.out.println("Lahore Lions: " + match.getTeam1Score());
        System.out.println("Karachi Kings: " + match.getTeam2Score());
        System.out.println("Status: " + match.getStatus());
    }
}