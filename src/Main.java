import models.*;

public class Main {
    public static void main(String[] args) {

        Player p1 = new Player("Ali", 22, "03001234567",
                "Forward", 10);

        Player p2 = new Player("Ahmed", 23, "03007654321",
                "Goalkeeper", 1);

        Team team = new Team("Lahore Lions", "Football");

        team.addPlayer(p1);
        team.addPlayer(p2);

        Tournament tournament = new Tournament(
                "National Football Cup",
                "Football",
                "2027-02-10",
                "Upcoming"
        );

        TournamentRegistration registration =
                new TournamentRegistration(
                        team,
                        tournament,
                        "2027-01-20"
                );

        System.out.println("Team: " +
                registration.getTeam().getTeamName());

        System.out.println("Tournament: " +
                registration.getTournament().getTournamentName());

        System.out.println("Registration Date: " +
                registration.getRegistrationDate());

        System.out.println("Status: " +
                registration.getStatus());
    }
}