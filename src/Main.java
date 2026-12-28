import models.Team;
import services.TeamService;

public class Main {
    public static void main(String[] args) {

        TeamService service = new TeamService();

        Team t1 = new Team("Lahore Lions", "Football");
        Team t2 = new Team("Karachi Kings", "Cricket");
        Team t3 = new Team("Peshawar Panthers", "Football");

        service.addTeam(t1);
        service.addTeam(t2);
        service.addTeam(t3);

        System.out.println("Total Teams: " +
                service.getTotalTeams());

        for (Team team : service.getAllTeams()) {
            System.out.println(team.getTeamName()
                    + " - " + team.getSport());
        }
    }
}