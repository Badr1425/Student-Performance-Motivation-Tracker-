import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentLoginPanel extends JPanel {
    private ArrayList<Student> students;
    private MainFrame parent;

    public StudentLoginPanel(MainFrame parent, ArrayList<Student> students) {
        this.parent = parent;
        this.students = students;

        setLayout(new GridLayout(4, 2, 12, 12));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameField = new JTextField();

        JLabel idLabel = new JLabel("Student ID:");
        JTextField idField = new JTextField();

        JButton loginBtn = new JButton("Login");
        JButton backBtn = new JButton("Back");

        loginBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            if (name.isEmpty() || id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter name and ID.");
                return;
            }

            Student found = null;
            for (Student s : students) {
                if (s.getName().equalsIgnoreCase(name) && s.getId().equals(id)) {
                    found = s; break;
                }
            }

            if (found != null) {
                String panelName = "StudentDashboard_" + found.getId();

                // الوصول إلى cardPanel الموجود داخل MainFrame (هو أول عنصر تمت إضافته للإطار)
                if (parent.getContentPane().getComponentCount() > 0) {
                    Component comp = parent.getContentPane().getComponent(0);
                    if (comp instanceof JPanel) {
                        JPanel cards = (JPanel) comp;
                        LayoutManager lm = cards.getLayout();
                        if (lm instanceof CardLayout) {
                            // إذا ما كان مضاف من قبل، نضيفه
                            boolean exists = false;
                            for (Component c : cards.getComponents()) {
                                if (panelName.equals(c.getName())) { exists = true; break; }
                            }
                            if (!exists) {
                                StudentDashboardPanel panel = new StudentDashboardPanel(parent, found);
                                panel.setName(panelName);
                                cards.add(panel, panelName);
                            }
                            ((CardLayout) lm).show(cards, panelName);
                        }
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Student not found! Try again.");
            }
        });

        backBtn.addActionListener(e -> parent.showPanel("RoleSelection"));

        add(nameLabel); add(nameField);
        add(idLabel);   add(idField);
        add(loginBtn);  add(backBtn);
    }
}