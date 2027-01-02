
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

import models.Standing;
import services.StandingService;
import services.TeamService;
import services.MatchService;

public class StandingPanel extends JPanel {

    private StandingService standingService;
    private TeamService teamService;
    private MatchService matchService;

    private DefaultTableModel tableModel;

    public StandingPanel(
            TeamService teamService,
            MatchService matchService,
            Runnable onBack) {

        this.teamService = teamService;
        this.matchService = matchService;
        this.standingService = new StandingService();

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "Tournament Points Table",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        String[] columns = {
                "Team Name",
                "Played",
                "Wins",
                "Draws",
                "Losses",
                "Points"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton refreshButton = new JButton("Refresh Standings");
        JButton backButton = new JButton("Back to Dashboard");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);

        add(heading, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadStandings());

        backButton.addActionListener(e -> onBack.run());

        loadStandings();
    }

    private void loadStandings() {

        tableModel.setRowCount(0);

        ArrayList<Standing> standings =
                standingService.calculateStandings(
                        teamService, matchService);

        for (Standing standing : standings) {

            Object[] row = {
                    standing.getTeam().getTeamName(),
                    standing.getPlayed(),
                    standing.getWins(),
                    standing.getDraws(),
                    standing.getLosses(),
                    standing.getPoints()
            };

            tableModel.addRow(row);
        }
    }
}
