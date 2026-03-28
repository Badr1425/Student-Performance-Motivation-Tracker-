import javax.swing.*;
import java.awt.*;

public class StudentDashboardPanel extends JPanel {
    private final Student student;

    public StudentDashboardPanel(MainFrame parent, Student student) {
        this.student = student;

        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("Welcome, " + student.getName() + " (ID: " + student.getId() + ")", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        // لوحة المعلومات
        JPanel infoPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        infoPanel.add(new JLabel("Attendance:"));   infoPanel.add(new JLabel(student.getAttendance() + "%"));
        infoPanel.add(new JLabel("Study Hours:"));  infoPanel.add(new JLabel(String.valueOf(student.getStudyHours())));
        infoPanel.add(new JLabel("Participation:"));infoPanel.add(new JLabel(String.valueOf(student.getParticipation())));
        infoPanel.add(new JLabel("Behavior:"));     infoPanel.add(new JLabel(student.getBehavior()));
        infoPanel.add(new JLabel("Assignments:"));  infoPanel.add(new JLabel(String.valueOf(student.getAssignments())));
        infoPanel.add(new JLabel("Points:"));       infoPanel.add(new JLabel(String.valueOf(student.getPoints())));
        infoPanel.add(new JLabel("Status:"));       infoPanel.add(new JLabel(student.getStatus()));

        // منطقة الرسائل من الدكتور
        JTextArea messagesArea = new JTextArea();
        messagesArea.setEditable(false);
        for (String msg : student.getMessages()) {
            messagesArea.append(msg + "\n");
        }
        JScrollPane messageScroll = new JScrollPane(messagesArea);
        messageScroll.setBorder(BorderFactory.createTitledBorder("Messages from Teacher"));

        // وسط الشاشة: معلومات + رسائل
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 16, 16));
        centerPanel.add(infoPanel);
        centerPanel.add(messageScroll);

        // أزرار أسفل
        JButton certificateBtn = new JButton("View Certificate");
        certificateBtn.addActionListener(e -> {
            if (student.getPoints() >= 100) {
                JOptionPane.showMessageDialog(
                        this,
                        "🎓 Certificate of Excellence awarded to " + student.getName(),
                        "Certificate",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "You need 100 points to unlock the certificate.",
                        "Not Available",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> parent.showPanel("RoleSelection"));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(certificateBtn);
        bottomPanel.add(backBtn);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}