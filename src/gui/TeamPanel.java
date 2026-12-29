package gui;

import javax.swing.*;
import java.awt.*;

public class TeamPanel extends JPanel {

    public TeamPanel(Runnable onBack) {

        setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "Team Management",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JButton addButton = new JButton("Add Team");
        JButton viewButton = new JButton("View Teams");
        JButton backButton = new JButton("Back to Dashboard");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(backButton, BorderLayout.WEST);
        topPanel.add(heading, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        backButton.addActionListener(e -> onBack.run());
    }
}