package models;

public class Coach extends Person {

    private String specialization;
    private int experience;

    public Coach(String name, int age, String phone,
                 String specialization, int experience) {

        super(name, age, phone);

        this.specialization = specialization;
        this.experience = experience;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getExperience() {
        return experience;
    }

    @Override
    public String getRole() {
        return "Coach";
    }
}