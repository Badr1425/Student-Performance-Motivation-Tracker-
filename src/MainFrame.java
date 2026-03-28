import javax.swing.*;

import java.awt.*;       // هنا فيه CardLayout

import java.util.ArrayList;



public class MainFrame extends JFrame {

    private CardLayout cardLayout;

    private JPanel mainPanel;

    private ArrayList<Student> students; // قائمة مشتركة للطلاب



    public MainFrame() {

        setTitle("Student Monitoring System");

        setSize(1000, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);



        cardLayout = new CardLayout();

        mainPanel = new JPanel(cardLayout);



        students = FileManager.loadStudents(); // نخزن الطلاب هنا



        // إضافة الشاشات

        mainPanel.add(new WelcomePanel(this), "Welcome");

        mainPanel.add(new RoleSelectionPanel(this), "RoleSelection");

        mainPanel.add(new TeacherPanel(this, students), "Teacher");

        mainPanel.add(new StudentLoginPanel(this, students), "StudentLogin");

        mainPanel.add(new ExitPanel(), "Exit");



        add(mainPanel);

        showPanel("Welcome");

    }



    public void showPanel(String name) {

        cardLayout.show(mainPanel, name);

    }

}