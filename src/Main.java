import models.Player;

public class Main {

    public static void main(String[] args) {

        Player player = new Player(
                "Ali", 22, "03001234567",
                "Forward", 10
        );

        System.out.println("Name: " + player.getName());
        System.out.println("Age: " + player.getAge());
        System.out.println("Position: " + player.getPosition());
        System.out.println("Jersey Number: " + player.getJerseyNumber());
        System.out.println("Role: " + player.getRole());
    }
}