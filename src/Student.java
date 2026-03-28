import java.util.ArrayList;

public class Student extends User implements Evaluatable {

    private int attendance;
    private int studyHours;
    private int participation;
    private String behavior;
    private int assignments;
    private int points;

    private ArrayList<String> messages = new ArrayList<>();

    public Student(String name, String id, int attendance, int studyHours,
                   int participation, String behavior, int assignments, int points) {

        super(name, id);

        this.attendance = attendance;
        this.studyHours = studyHours;
        this.participation = participation;
        this.behavior = behavior;
        this.assignments = assignments;
        this.points = points;
    }

    // Getters
    public int getAttendance() { return attendance; }
    public int getStudyHours() { return studyHours; }
    public int getParticipation() { return participation; }
    public String getBehavior() { return behavior; }
    public int getAssignments() { return assignments; }
    public int getPoints() { return points; }

    // Setters
    public void setAttendance(int attendance) { this.attendance = attendance; }
    public void setStudyHours(int studyHours) { this.studyHours = studyHours; }
    public void setParticipation(int participation) { this.participation = participation; }
    public void setBehavior(String behavior) { this.behavior = behavior; }
    public void setAssignments(int assignments) { this.assignments = assignments; }
    public void setPoints(int points) { this.points = points; }

    // Messages
    public void addMessage(String msg) { messages.add(msg); }
    public ArrayList<String> getMessages() { return messages; }

    // Polymorphism
    @Override
    public String getRole() {
        return "Student";
    }

    // Interface + Polymorphism
    @Override
    public String getStatus() {
        if (points >= 100) {
            return "Excellent 🟢 👑";
        } else if (attendance < 50 || assignments > 3 || "Weak".equalsIgnoreCase(behavior)) {
            return "In Danger 🔴";
        } else if (attendance < 70 || assignments > 1) {
            return "Average 🟡";
        } else {
            return "Excellent 🟢";
        }
    }
}