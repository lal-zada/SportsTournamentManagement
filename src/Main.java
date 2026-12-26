import models.Tournament;

public class Main {

    public static void main(String[] args) {

        Tournament tournament = new Tournament(
                "Lahore Sports Cup",
                "Football",
                "2027-01-15",
                "Upcoming"
        );

        System.out.println("Tournament: " +
                tournament.getTournamentName());

        System.out.println("Sport: " +
                tournament.getSport());

        System.out.println("Start Date: " +
                tournament.getStartDate());

        System.out.println("Status: " +
                tournament.getStatus());

        tournament.setStatus("Ongoing");

        System.out.println("Updated Status: " +
                tournament.getStatus());
    }
}