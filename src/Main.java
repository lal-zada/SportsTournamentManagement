import models.Tournament;
import services.TournamentService;

public class Main {
    public static void main(String[] args) {

        TournamentService service = new TournamentService();

        Tournament t1 = new Tournament(
                "National Football Cup",
                "Football",
                "2027-02-10",
                "Upcoming"
        );

        Tournament t2 = new Tournament(
                "National Cricket Cup",
                "Cricket",
                "2027-03-15",
                "Upcoming"
        );

        service.addTournament(t1);
        service.addTournament(t2);

        System.out.println("Total Tournaments: " +
                service.getTotalTournaments());

        for (Tournament tournament : service.getAllTournaments()) {
            System.out.println(tournament.getTournamentName());
        }
    }
}