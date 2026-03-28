import javax.swing.*;
import java.awt.*;

public class NotesPanel extends JPanel {
    public NotesPanel(MainFrame parent, String studentName) {
        setLayout(new BorderLayout());

        JLabel label = new JLabel("Send a note to " + studentName, JLabel.CENTER);
        JTextArea noteArea = new JTextArea(10, 40);

        JButton sendBtn = new JButton("Send");
        sendBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Message sent to " + studentName + ": " + noteArea.getText(),
                    "Message Sent", JOptionPane.INFORMATION_MESSAGE);
            noteArea.setText("");
        });

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> parent.showPanel("Teacher"));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(sendBtn);
        bottomPanel.add(backBtn);

        add(label, BorderLayout.NORTH);
        add(new JScrollPane(noteArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}