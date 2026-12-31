
package gui;

import javax.swing.*;
import java.awt.*;
import models.Tournament;
import services.TournamentService;

public class TournamentPanel extends JPanel {

    private TournamentService tournamentService;

    public TournamentPanel(TournamentService tournamentService,
                           Runnable onBack) {

        this.tournamentService = tournamentService;

        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "Tournament Management",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JButton addButton = new JButton("Add Tournament");
        JButton viewButton = new JButton("View Tournaments");
        JButton removeButton = new JButton("Remove Tournament");
        JButton updateButton = new JButton("Update Status");
        JButton backButton = new JButton("Back to Dashboard");

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(updateButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(backButton, BorderLayout.WEST);
        topPanel.add(heading, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        // Back to Dashboard
        backButton.addActionListener(e -> onBack.run());

        // Add Tournament
        addButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(
                    this, "Enter Tournament Name:");

            if (name == null || name.trim().isEmpty()) return;

            String sport = JOptionPane.showInputDialog(
                    this, "Enter Sport:");

            if (sport == null || sport.trim().isEmpty()) return;

            String date = JOptionPane.showInputDialog(
                    this, "Enter Start Date (DD-MM-YYYY):");

            if (date == null || date.trim().isEmpty()) return;

            Tournament tournament = new Tournament(
                    name.trim(),
                    sport.trim(),
                    date.trim(),
                    "Upcoming"
            );

            tournamentService.addTournament(tournament);

            JOptionPane.showMessageDialog(
                    this, "Tournament Added Successfully!");
        });

        // View Tournaments
        viewButton.addActionListener(e -> {

            if (tournamentService.getAllTournaments().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "No tournaments have been registered yet.");

                return;
            }

            StringBuilder tournamentList = new StringBuilder();

            for (Tournament tournament :
                    tournamentService.getAllTournaments()) {

                tournamentList.append("Tournament: ")
                        .append(tournament.getTournamentName())
                        .append("\nSport: ")
                        .append(tournament.getSport())
                        .append("\nStart Date: ")
                        .append(tournament.getStartDate())
                        .append("\nStatus: ")
                        .append(tournament.getStatus())
                        .append("\n\n----------------------\n\n");
            }

            JTextArea textArea = new JTextArea(
                    tournamentList.toString(), 20, 40);

            textArea.setEditable(false);

            JOptionPane.showMessageDialog(
                    this,
                    new JScrollPane(textArea),
                    "Registered Tournaments",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Remove Tournament
        removeButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(
                    this, "Enter Tournament Name to Remove:");

            if (name == null || name.trim().isEmpty()) return;

            boolean removed = tournamentService.removeTournament(
                    name.trim());

            if (removed) {
                JOptionPane.showMessageDialog(
                        this, "Tournament Removed Successfully!");
            } else {
                JOptionPane.showMessageDialog(
                        this, "Tournament Not Found!");
            }
        });

        // Update Tournament Status
        updateButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(
                    this, "Enter Tournament Name:");

            if (name == null || name.trim().isEmpty()) return;

            String[] statuses = {
                    "Upcoming", "Ongoing", "Completed", "Cancelled"
            };

            String newStatus = (String) JOptionPane.showInputDialog(
                    this,
                    "Select New Status:",
                    "Update Tournament Status",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    statuses,
                    statuses[0]
            );

            if (newStatus == null) return;

            boolean updated = tournamentService.updateTournamentStatus(
                    name.trim(), newStatus);

            if (updated) {
                JOptionPane.showMessageDialog(
                        this, "Tournament Status Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(
                        this, "Tournament Not Found!");
            }
        });
    }
}
