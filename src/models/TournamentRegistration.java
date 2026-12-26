package models;

public class TournamentRegistration {
    private Team team;
    private Tournament tournament;
    private String registrationDate;
    private String status;

    public TournamentRegistration(Team team, Tournament tournament,
                                  String registrationDate) {
        this.team = team;
        this.tournament = tournament;
        this.registrationDate = registrationDate;
        this.status = "Registered";
    }

    public Team getTeam() {
        return team;
    }

    public Tournament getTournament() {
        return tournament;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}