package gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Sports Tournament Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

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

        add(heading, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}