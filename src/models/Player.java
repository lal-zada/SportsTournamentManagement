package models;

public class Player extends Person {

    private String position;
    private int jerseyNumber;

    public Player(String name, int age, String phone,
                  String position, int jerseyNumber) {

        super(name, age, phone);

        this.position = position;
        this.jerseyNumber = jerseyNumber;
    }

    public String getPosition() {
        return position;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    @Override
    public String getRole() {
        return "Player";
    }
}