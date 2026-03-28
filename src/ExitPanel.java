import javax.swing.*;
import java.awt.*;

public class ExitPanel extends JPanel {
    public ExitPanel() {
        setLayout(new BorderLayout());
        JLabel thankYouLabel = new JLabel("Thank you for using the system!", JLabel.CENTER);
        thankYouLabel.setFont(new Font("Arial", Font.BOLD, 28));
        add(thankYouLabel, BorderLayout.CENTER);
    }
}