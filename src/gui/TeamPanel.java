
package gui;

import javax.swing.*;
import java.awt.*;
import models.Team;
import models.Player;
import services.TeamService;

public class TeamPanel extends JPanel {

    private TeamService teamService;

    public TeamPanel(TeamService teamService, Runnable onBack) {

        this.teamService = teamService;

        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "Team Management",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JButton addButton = new JButton("Add Team");
        JButton viewButton = new JButton("View Teams");
        JButton removeButton = new JButton("Remove Team");
        JButton backButton = new JButton("Back to Dashboard");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(removeButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(backButton, BorderLayout.WEST);
        topPanel.add(heading, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        // Back to Dashboard
        backButton.addActionListener(e -> onBack.run());

        // Add Team
        addButton.addActionListener(e -> {

            String teamName = JOptionPane.showInputDialog(
                    this, "Enter Team Name:");

            if (teamName == null || teamName.trim().isEmpty()) return;

            String sport = JOptionPane.showInputDialog(
                    this, "Enter Sport:");

            if (sport == null || sport.trim().isEmpty()) return;

            Team team = new Team(
                    teamName.trim(),
                    sport.trim()
            );

            teamService.addTeam(team);

            JOptionPane.showMessageDialog(
                    this, "Team Added Successfully!");
        });

        // View Teams and Assigned Players
        viewButton.addActionListener(e -> {

            if (teamService.getAllTeams().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "No teams have been registered yet.");

                return;
            }

            StringBuilder teamList = new StringBuilder();

            for (Team team : teamService.getAllTeams()) {

                teamList.append("Team: ")
                        .append(team.getTeamName())
                        .append("\nSport: ")
                        .append(team.getSport())
                        .append("\nTotal Players: ")
                        .append(team.getTotalPlayers())
                        .append("\nPlayers:\n");

                if (team.getPlayers().isEmpty()) {

                    teamList.append("No players assigned yet.\n");

                } else {

                    for (Player player : team.getPlayers()) {

                        teamList.append("- ")
                                .append(player.getName())
                                .append(" (")
                                .append(player.getPosition())
                                .append(")\n");
                    }
                }

                teamList.append("\n----------------------\n\n");
            }

            JTextArea textArea = new JTextArea(
                    teamList.toString(), 20, 40);

            textArea.setEditable(false);

            JScrollPane scrollPane = new JScrollPane(textArea);

            JOptionPane.showMessageDialog(
                    this,
                    scrollPane,
                    "Teams and Their Players",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Remove Team
        removeButton.addActionListener(e -> {

            String teamName = JOptionPane.showInputDialog(
                    this, "Enter Team Name to Remove:");

            if (teamName == null || teamName.trim().isEmpty()) return;

            boolean removed = teamService.removeTeam(teamName.trim());

            if (removed) {

                JOptionPane.showMessageDialog(
                        this, "Team Removed Successfully!");

            } else {

                JOptionPane.showMessageDialog(
                        this, "Team Not Found!");
            }
        });
    }
}
