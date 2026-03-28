import javax.swing.*;
import java.awt.*;

public class WelcomePanel extends JPanel {
    public WelcomePanel(MainFrame parent) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Welcome to Student Performance & Motivation Tracker", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(e -> parent.showPanel("RoleSelection"));

        add(title, BorderLayout.CENTER);
        add(nextButton, BorderLayout.SOUTH);
    }
}