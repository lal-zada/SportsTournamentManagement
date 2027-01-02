
package gui;

import javax.swing.*;
import java.awt.*;

import services.TeamService;
import services.PlayerService;
import services.TournamentService;
import services.MatchService;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Sports Tournament Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        JPanel dashboardPanel = new JPanel(new BorderLayout());

        JLabel heading = new JLabel(
                "Sports Tournament Management System",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(5, 1, 10, 10));

        JButton teamButton = new JButton("Manage Teams");
        JButton playerButton = new JButton("Manage Players");
        JButton tournamentButton = new JButton("Manage Tournaments");
        JButton matchButton = new JButton("Manage Matches");
        JButton standingButton = new JButton("View Standings");

        menuPanel.add(teamButton);
        menuPanel.add(playerButton);
        menuPanel.add(tournamentButton);
        menuPanel.add(matchButton);
        menuPanel.add(standingButton);

        dashboardPanel.add(heading, BorderLayout.NORTH);
        dashboardPanel.add(menuPanel, BorderLayout.CENTER);

        // Create shared services
        TeamService teamService = new TeamService();
        PlayerService playerService = new PlayerService();
        TournamentService tournamentService = new TournamentService();
        MatchService matchService = new MatchService();

        // Create management panels
        TeamPanel teamPanel = new TeamPanel(
                teamService,
                () -> cardLayout.show(mainPanel, "Dashboard")
        );

        PlayerPanel playerPanel = new PlayerPanel(
                playerService,
                teamService,
                () -> cardLayout.show(mainPanel, "Dashboard")
        );

        TournamentPanel tournamentPanel = new TournamentPanel(
                tournamentService,
                () -> cardLayout.show(mainPanel, "Dashboard")
        );

        MatchPanel matchPanel = new MatchPanel(
                matchService,
                teamService,
                () -> cardLayout.show(mainPanel, "Dashboard")
        );

        // Create standings panel
        StandingPanel standingPanel = new StandingPanel(
                teamService,
                matchService,
                () -> cardLayout.show(mainPanel, "Dashboard")
        );

        // Add all panels to main panel
        mainPanel.add(dashboardPanel, "Dashboard");
        mainPanel.add(teamPanel, "Teams");
        mainPanel.add(playerPanel, "Players");
        mainPanel.add(tournamentPanel, "Tournaments");
        mainPanel.add(matchPanel, "Matches");
        mainPanel.add(standingPanel, "Standings");

        // Dashboard button actions
        teamButton.addActionListener(e ->
                cardLayout.show(mainPanel, "Teams")
        );

        playerButton.addActionListener(e ->
                cardLayout.show(mainPanel, "Players")
        );

        tournamentButton.addActionListener(e ->
                cardLayout.show(mainPanel, "Tournaments")
        );

        matchButton.addActionListener(e ->
                cardLayout.show(mainPanel, "Matches")
        );

        standingButton.addActionListener(e ->
                cardLayout.show(mainPanel, "Standings")
        );

        add(mainPanel);
        setVisible(true);
    }
}
