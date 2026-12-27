package models;

public class Standing {
    private Team team;
    private int played;
    private int wins;
    private int draws;
    private int losses;
    private int points;

    public Standing(Team team) {
        this.team = team;
        this.played = 0;
        this.wins = 0;
        this.draws = 0;
        this.losses = 0;
        this.points = 0;
    }

    public Team getTeam() {
        return team;
    }

    public int getPlayed() {
        return played;
    }

    public int getWins() {
        return wins;
    }

    public int getDraws() {
        return draws;
    }

    public int getLosses() {
        return losses;
    }

    public int getPoints() {
        return points;
    }

    public void recordWin() {
        played++;
        wins++;
        points += 3;
    }

    public void recordDraw() {
        played++;
        draws++;
        points += 1;
    }

    public void recordLoss() {
        played++;
        losses++;
    }
}