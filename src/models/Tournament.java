package models;

public class Tournament {

    private String tournamentName;
    private String sport;
    private String startDate;
    private String status;

    public Tournament(String tournamentName, String sport,
                      String startDate, String status) {

        this.tournamentName = tournamentName;
        this.sport = sport;
        this.startDate = startDate;
        this.status = status;
    }

    public String getTournamentName() {
        return tournamentName;
    }

    public String getSport() {
        return sport;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}