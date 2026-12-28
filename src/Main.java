import models.Player;
import services.PlayerService;

public class Main {
    public static void main(String[] args) {

        PlayerService service = new PlayerService();

        Player p1 = new Player(
                "Ali", 22, "03001234567", "Forward", 10);

        Player p2 = new Player(
                "Ahmed", 23, "03007654321", "Goalkeeper", 1);

        Player p3 = new Player(
                "Usman", 21, "03001112222", "Defender", 5);

        service.addPlayer(p1);
        service.addPlayer(p2);
        service.addPlayer(p3);

        System.out.println("Total Players: " +
                service.getTotalPlayers());

        for (Player player : service.getAllPlayers()) {
            System.out.println(
                    player.getName() + " - " +
                            player.getPosition() + " - Jersey: " +
                            player.getJerseyNumber()
            );
        }
    }
}