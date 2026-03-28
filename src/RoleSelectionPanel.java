import javax.swing.*;
import java.awt.*;

public class RoleSelectionPanel extends JPanel {
    public RoleSelectionPanel(MainFrame parent) {
        setLayout(new GridLayout(3, 1, 20, 20));

        JLabel label = new JLabel("Choose your role", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));

        JButton teacherBtn = new JButton("Enter as Teacher");
        JButton studentBtn = new JButton("Enter as Student");

        teacherBtn.addActionListener(e -> parent.showPanel("Teacher"));
        studentBtn.addActionListener(e -> parent.showPanel("StudentLogin"));

        add(label);
        add(teacherBtn);
        add(studentBtn);
    }
}