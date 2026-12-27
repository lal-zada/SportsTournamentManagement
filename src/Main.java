import models.*;

public class Main {
    public static void main(String[] args) {

        Team team = new Team("Lahore Lions", "Football");

        Standing standing = new Standing(team);

        standing.recordWin();
        standing.recordWin();
        standing.recordDraw();
        standing.recordLoss();

        System.out.println("Team: " +
                standing.getTeam().getTeamName());

        System.out.println("Matches Played: " +
                standing.getPlayed());

        System.out.println("Wins: " +
                standing.getWins());

        System.out.println("Draws: " +
                standing.getDraws());

        System.out.println("Losses: " +
                standing.getLosses());

        System.out.println("Total Points: " +
                standing.getPoints());
    }
}