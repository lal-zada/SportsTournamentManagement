
package gui;

import javax.swing.*;
import java.awt.*;
import models.Player;
import models.Team;
import services.PlayerService;
import services.TeamService;
import java.util.ArrayList;

public class PlayerPanel extends JPanel {

    private PlayerService playerService;
    private TeamService teamService;

    public PlayerPanel(PlayerService playerService,
                       TeamService teamService,
                       Runnable onBack) {

        this.playerService = playerService;
        this.teamService = teamService;

        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "Player Management",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JButton addButton = new JButton("Add Player");
        JButton viewButton = new JButton("View Players");
        JButton removeButton = new JButton("Remove Player");
        JButton assignButton = new JButton("Assign Player to Team");
        JButton backButton = new JButton("Back to Dashboard");

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10));

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(assignButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(backButton, BorderLayout.WEST);
        topPanel.add(heading, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        backButton.addActionListener(e -> onBack.run());

        // Add Player
        addButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(
                    this, "Enter Player Name:");

            if (name == null || name.trim().isEmpty()) return;

            String ageInput = JOptionPane.showInputDialog(
                    this, "Enter Player Age:");

            if (ageInput == null) return;

            try {

                int age = Integer.parseInt(ageInput);

                if (age <= 0) {
                    JOptionPane.showMessageDialog(this, "Age must be greater than zero.");
                    return;
                }

                String phone = JOptionPane.showInputDialog(
                        this, "Enter Phone Number:");

                if (phone == null || phone.trim().isEmpty()) return;

                String position = JOptionPane.showInputDialog(
                        this, "Enter Player Position:");

                if (position == null || position.trim().isEmpty()) return;

                String jerseyInput = JOptionPane.showInputDialog(
                        this, "Enter Jersey Number:");

                if (jerseyInput == null) return;

                int jerseyNumber = Integer.parseInt(jerseyInput);

                if (jerseyNumber <= 0) {
                    JOptionPane.showMessageDialog(this, "Jersey number must be greater than zero.");
                    return;
                }

                Player player = new Player(
                        name.trim(),
                        age,
                        phone.trim(),
                        position.trim(),
                        jerseyNumber
                );

                playerService.addPlayer(player);

                JOptionPane.showMessageDialog(
                        this, "Player Added Successfully!");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this, "Please enter valid numbers.");
            }
        });

        // View Players
        viewButton.addActionListener(e -> {

            if (playerService.getAllPlayers().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "No players have been registered yet.");
                return;
            }

            StringBuilder playerList = new StringBuilder();

            for (Player player : playerService.getAllPlayers()) {

                playerList.append("Name: ")
                        .append(player.getName())
                        .append("\nAge: ")
                        .append(player.getAge())
                        .append("\nPhone: ")
                        .append(player.getPhone())
                        .append("\nPosition: ")
                        .append(player.getPosition())
                        .append("\nJersey Number: ")
                        .append(player.getJerseyNumber())
                        .append("\n\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    playerList.toString(),
                    "Registered Players",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Remove Player
        removeButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(
                    this, "Enter Player Name to Remove:");

            if (name == null || name.trim().isEmpty()) return;

            boolean removed = playerService.removePlayer(name.trim());

            if (removed) {
                JOptionPane.showMessageDialog(
                        this, "Player Removed Successfully!");
            } else {
                JOptionPane.showMessageDialog(
                        this, "Player Not Found!");
            }
        });

        // Assign Player to Team
        assignButton.addActionListener(e -> {

            if (playerService.getAllPlayers().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Please add a player first.");
                return;
            }

            if (teamService.getAllTeams().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Please add a team first.");
                return;
            }

            String playerName = JOptionPane.showInputDialog(
                    this, "Enter Player Name:");

            if (playerName == null || playerName.trim().isEmpty()) return;

            Player selectedPlayer = null;

            for (Player player : playerService.getAllPlayers()) {
                if (player.getName().equalsIgnoreCase(playerName.trim())) {
                    selectedPlayer = player;
                    break;
                }
            }

            if (selectedPlayer == null) {
                JOptionPane.showMessageDialog(
                        this, "Player Not Found!");
                return;
            }

            ArrayList<Team> teams = teamService.getAllTeams();

            String[] teamNames = new String[teams.size()];

            for (int i = 0; i < teams.size(); i++) {
                teamNames[i] = teams.get(i).getTeamName();
            }

            String selectedTeam = (String) JOptionPane.showInputDialog(
                    this,
                    "Select a Team:",
                    "Assign Player",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    teamNames,
                    teamNames[0]
            );

            if (selectedTeam == null) return;

            for (Team team : teams) {
                if (team.getTeamName().equals(selectedTeam)) {
                    team.addPlayer(selectedPlayer);

                    JOptionPane.showMessageDialog(
                            this,
                            "Player Assigned to " + selectedTeam + " Successfully!"
                    );
                    break;
                }
            }
        });
    }
}
