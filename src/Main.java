import models.*;
import services.StandingService;

public class Main {
    public static void main(String[] args) {

        StandingService service = new StandingService();

        Team team1 = new Team("Lahore Lions", "Football");
        Team team2 = new Team("Karachi Kings", "Football");
        Team team3 = new Team("Peshawar Panthers", "Football");

        Standing s1 = new Standing(team1);
        Standing s2 = new Standing(team2);
        Standing s3 = new Standing(team3);

        s1.recordWin();
        s1.recordWin();
        s1.recordDraw();

        s2.recordWin();
        s2.recordLoss();

        s3.recordDraw();
        s3.recordLoss();

        service.addStanding(s1);
        service.addStanding(s2);
        service.addStanding(s3);

        System.out.println("Total Teams: " +
                service.getTotalTeams());

        for (Standing s : service.getAllStandings()) {
            System.out.println(
                    s.getTeam().getTeamName() +
                            " | Played: " + s.getPlayed() +
                            " | Points: " + s.getPoints()
            );
        }
    }
}