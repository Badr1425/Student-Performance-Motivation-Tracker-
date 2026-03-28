import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TeacherPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private ArrayList<Student> students;
    private MainFrame parent;

    public TeacherPanel(MainFrame parent, ArrayList<Student> students) {
        this.parent = parent;
        this.students = students;

        setLayout(new BorderLayout());

        String[] columns = {
                "Name", "ID", "Attendance", "Study Hours", "Participation",
                "Behavior", "Pending Assignments", "Points", "Status"
        };
        model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // 🎨 تلوين الصفوف حسب الحالة
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table,
                                                           Object value,
                                                           boolean isSelected,
                                                           boolean hasFocus,
                                                           int row,
                                                           int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                String status = (String) table.getModel().getValueAt(row, 8); // عمود الحالة
                if (status.toLowerCase().contains("danger")) {
                    c.setBackground(Color.PINK);
                } else if (status.toLowerCase().contains("average")) {
                    c.setBackground(Color.YELLOW);
                } else {
                    c.setBackground(Color.GREEN);
                }

                if (isSelected) c.setBackground(Color.LIGHT_GRAY); // لون التحديد
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);

        // 🧑‍🎓 تعبئة أولية للطلاب
        if (students.isEmpty()) {
            addStudent(new Student("BADR", "1", 80, 10, 5, "Good", 1, 90));
            addStudent(new Student("MOHAMMED", "2", 60, 5, 2, "Weak", 2, 40));
            addStudent(new Student("ANAS", "3", 100, 15, 10, "Excellent", 0, 100));
            addStudent(new Student("AHMED", "4", 50, 4, 1, "Weak", 3, 30));
            addStudent(new Student("ALAA", "5", 90, 12, 6, "Good", 0, 70));
            addStudent(new Student("ISSE", "6", 70, 8, 4, "Average", 1, 55));
        } else {
            refreshTable();
        }

        // ✍ الضغط على طالب لإرسال ملاحظات
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    String id = model.getValueAt(row, 1).toString();
                    Student s = findById(id);
                    if (s != null) {
                        String note = JOptionPane.showInputDialog(
                                TeacherPanel.this,
                                "Write a note for " + s.getName() + ":",
                                "Add Note",
                                JOptionPane.PLAIN_MESSAGE
                        );
                        if (note != null && !note.trim().isEmpty()) {
                            s.addMessage("From Teacher: " + note.trim());
                            JOptionPane.showMessageDialog(TeacherPanel.this,
                                    "Note sent to " + s.getName() + " successfully!");
                        }
                    }
                }
            }
        });

        // زر إضافة طالب
        JButton addBtn = new JButton("Add Student");
        addBtn.addActionListener(e -> openAddStudentDialog());

        // زر رجوع
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> parent.showPanel("RoleSelection"));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(addBtn);
        bottomPanel.add(backButton);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private Student findById(String id) {
        for (Student s : students) if (s.getId().equals(id)) return s;
        return null;
    }

    private void openAddStudentDialog() {
        JTextField nameField = new JTextField();
        JTextField idField = new JTextField();
        JTextField attendanceField = new JTextField();
        JTextField hoursField = new JTextField();
        JTextField participationField = new JTextField();
        JTextField behaviorField = new JTextField();
        JTextField assignmentsField = new JTextField();
        JTextField pointsField = new JTextField();

        Object[] fields = {
                "Name:", nameField,
                "ID:", idField,
                "Attendance %:", attendanceField,
                "Study Hours:", hoursField,
                "Participation:", participationField,
                "Behavior:", behaviorField,
                "Pending Assignments:", assignmentsField,
                "Points:", pointsField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add New Student", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Student s = new Student(
                        nameField.getText().trim(),
                        idField.getText().trim(),
                        Integer.parseInt(attendanceField.getText().trim()),
                        Integer.parseInt(hoursField.getText().trim()),
                        Integer.parseInt(participationField.getText().trim()),
                        behaviorField.getText().trim(),
                        Integer.parseInt(assignmentsField.getText().trim()),
                        Integer.parseInt(pointsField.getText().trim())
                );
                addStudent(s);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input! Please enter valid values.");
            }
        }
    }

    private void addStudent(Student s) {
        students.add(s);
        FileManager.saveStudents(students); //
        refreshTable();
    }

    private void refreshTable() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator
                .comparingInt(this::statusRank)
                .thenComparing((Student s) -> s.getPoints(), Comparator.reverseOrder())
                .thenComparing(Student::getName, String.CASE_INSENSITIVE_ORDER)
        );

        model.setRowCount(0);
        for (Student s : sorted) {
            model.addRow(new Object[]{
                    s.getName(),
                    s.getId(),
                    s.getAttendance() + "%",
                    s.getStudyHours(),
                    s.getParticipation(),
                    s.getBehavior(),
                    s.getAssignments(),
                    s.getPoints(),
                    s.getStatus()
            });
        }
    }

    private int statusRank(Student s) {
        String st = s.getStatus().toLowerCase();
        if (st.contains("danger")) return 2;
        if (st.contains("average")) return 1;
        return 0;
    }
}