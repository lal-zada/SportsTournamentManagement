
package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import models.Match;
import models.Team;
import services.MatchService;
import services.TeamService;

public class MatchPanel extends JPanel {

    private MatchService matchService;
    private TeamService teamService;

    public MatchPanel(MatchService matchService,
                      TeamService teamService,
                      Runnable onBack) {

        this.matchService = matchService;
        this.teamService = teamService;

        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "Match Management",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JButton scheduleButton = new JButton("Schedule Match");
        JButton viewButton = new JButton("View Matches");
        JButton scoreButton = new JButton("Enter Match Scores");
        JButton removeButton = new JButton("Remove Match");
        JButton backButton = new JButton("Back to Dashboard");

        JPanel buttonPanel = new JPanel(
                new GridLayout(2, 2, 10, 10)
        );

        buttonPanel.add(scheduleButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(scoreButton);
        buttonPanel.add(removeButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(backButton, BorderLayout.WEST);
        topPanel.add(heading, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        // Back to Dashboard
        backButton.addActionListener(e -> onBack.run());

        // Schedule Match
        scheduleButton.addActionListener(e -> {

            ArrayList<Team> teams = teamService.getAllTeams();

            if (teams.size() < 2) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please add at least two teams first."
                );
                return;
            }

            String[] teamNames = new String[teams.size()];

            for (int i = 0; i < teams.size(); i++) {
                teamNames[i] = teams.get(i).getTeamName();
            }

            String team1Name = (String) JOptionPane.showInputDialog(
                    this, "Select First Team:",
                    "Schedule Match",
                    JOptionPane.QUESTION_MESSAGE,
                    null, teamNames, teamNames[0]
            );

            if (team1Name == null) return;

            String team2Name = (String) JOptionPane.showInputDialog(
                    this, "Select Second Team:",
                    "Schedule Match",
                    JOptionPane.QUESTION_MESSAGE,
                    null, teamNames, teamNames[0]
            );

            if (team2Name == null) return;

            if (team1Name.equals(team2Name)) {
                JOptionPane.showMessageDialog(
                        this, "A team cannot play against itself."
                );
                return;
            }

            Team team1 = null;
            Team team2 = null;

            for (Team team : teams) {
                if (team.getTeamName().equals(team1Name)) {
                    team1 = team;
                }
                if (team.getTeamName().equals(team2Name)) {
                    team2 = team;
                }
            }

            String matchDate = JOptionPane.showInputDialog(
                    this, "Enter Match Date (DD-MM-YYYY):"
            );

            if (matchDate == null || matchDate.trim().isEmpty()) {
                return;
            }

            Match match = new Match(
                    team1, team2, matchDate.trim()
            );

            matchService.addMatch(match);

            JOptionPane.showMessageDialog(
                    this, "Match Scheduled Successfully!"
            );
        });

        // View Matches
        viewButton.addActionListener(e -> {

            if (matchService.getAllMatches().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "No matches have been scheduled yet."
                );
                return;
            }

            StringBuilder matchList = new StringBuilder();

            for (Match match : matchService.getAllMatches()) {

                matchList.append("Team 1: ")
                        .append(match.getTeam1().getTeamName())
                        .append("\nTeam 2: ")
                        .append(match.getTeam2().getTeamName())
                        .append("\nMatch Date: ")
                        .append(match.getMatchDate())
                        .append("\nScore: ")
                        .append(match.getTeam1Score())
                        .append(" - ")
                        .append(match.getTeam2Score())
                        .append("\nStatus: ")
                        .append(match.getStatus())
                        .append("\n\n----------------------\n\n");
            }

            JTextArea textArea = new JTextArea(
                    matchList.toString(), 20, 40
            );

            textArea.setEditable(false);

            JOptionPane.showMessageDialog(
                    this,
                    new JScrollPane(textArea),
                    "Scheduled Matches",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Enter Match Scores
        scoreButton.addActionListener(e -> {

            ArrayList<Match> matches = matchService.getAllMatches();

            if (matches.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "No matches available."
                );
                return;
            }

            String[] matchNames = new String[matches.size()];

            for (int i = 0; i < matches.size(); i++) {
                Match match = matches.get(i);

                matchNames[i] = match.getTeam1().getTeamName()
                        + " vs "
                        + match.getTeam2().getTeamName();
            }

            String selected = (String) JOptionPane.showInputDialog(
                    this,
                    "Select Match:",
                    "Enter Scores",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    matchNames,
                    matchNames[0]
            );

            if (selected == null) return;

            int selectedIndex = -1;

            for (int i = 0; i < matchNames.length; i++) {
                if (matchNames[i].equals(selected)) {
                    selectedIndex = i;
                    break;
                }
            }

            Match match = matches.get(selectedIndex);

            String score1Input = JOptionPane.showInputDialog(
                    this, "Enter score for "
                            + match.getTeam1().getTeamName() + ":"
            );

            if (score1Input == null) return;

            String score2Input = JOptionPane.showInputDialog(
                    this, "Enter score for "
                            + match.getTeam2().getTeamName() + ":"
            );

            if (score2Input == null) return;

            try {

                int score1 = Integer.parseInt(score1Input);
                int score2 = Integer.parseInt(score2Input);

                if (score1 < 0 || score2 < 0) {
                    JOptionPane.showMessageDialog(
                            this, "Scores cannot be negative."
                    );
                    return;
                }

                match.setResult(score1, score2);

                JOptionPane.showMessageDialog(
                        this, "Match Result Updated Successfully!"
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this, "Please enter valid numeric scores."
                );
            }
        });

        // Remove Match
        removeButton.addActionListener(e -> {

            ArrayList<Match> matches = matchService.getAllMatches();

            if (matches.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "No matches available to remove."
                );
                return;
            }

            String[] matchNames = new String[matches.size()];

            for (int i = 0; i < matches.size(); i++) {
                Match match = matches.get(i);

                matchNames[i] = match.getTeam1().getTeamName()
                        + " vs "
                        + match.getTeam2().getTeamName()
                        + " (" + match.getMatchDate() + ")";
            }

            String selected = (String) JOptionPane.showInputDialog(
                    this,
                    "Select Match to Remove:",
                    "Remove Match",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    matchNames,
                    matchNames[0]
            );

            if (selected == null) return;

            int selectedIndex = -1;

            for (int i = 0; i < matchNames.length; i++) {
                if (matchNames[i].equals(selected)) {
                    selectedIndex = i;
                    break;
                }
            }

            if (selectedIndex >= 0) {

                matchService.removeMatch(matches.get(selectedIndex));

                JOptionPane.showMessageDialog(
                        this, "Match Removed Successfully!"
                );
            }
        });
    }
}
