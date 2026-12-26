package models;

public class Match {

    private Team team1;
    private Team team2;
    private String matchDate;
    private int team1Score;
    private int team2Score;
    private String status;

    public Match(Team team1, Team team2, String matchDate) {
        this.team1 = team1;
        this.team2 = team2;
        this.matchDate = matchDate;
        this.team1Score = 0;
        this.team2Score = 0;
        this.status = "Scheduled";
    }

    public Team getTeam1() {
        return team1;
    }

    public Team getTeam2() {
        return team2;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public int getTeam1Score() {
        return team1Score;
    }

    public int getTeam2Score() {
        return team2Score;
    }

    public String getStatus() {
        return status;
    }

    public void setResult(int team1Score, int team2Score) {
        if (team1Score >= 0 && team2Score >= 0) {
            this.team1Score = team1Score;
            this.team2Score = team2Score;
            this.status = "Completed";
        }
    }
}
