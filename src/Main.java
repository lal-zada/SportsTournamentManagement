import models.Player;
import models.Coach;

public class Main {

    public static void main(String[] args) {

        Player player = new Player(
                "Ali", 22, "03001234567",
                "Forward", 10
        );

        Coach coach = new Coach(
                "Ahmed", 40, "03009876543",
                "Football", 12
        );

        System.out.println("PLAYER");
        System.out.println(player.getName());
        System.out.println(player.getRole());

        System.out.println("\nCOACH");
        System.out.println(coach.getName());
        System.out.println(coach.getRole());
    }
}