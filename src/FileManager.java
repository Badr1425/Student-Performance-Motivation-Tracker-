import java.io.*;
import java.util.ArrayList;

public class FileManager {

    // حفظ الطلاب في الملف
    public static void saveStudents(ArrayList<Student> students) {
        try (PrintWriter pw = new PrintWriter("students.txt")) {
            for (Student s : students) {
                pw.println(
                        s.getName() + "," +
                                s.getId() + "," +
                                s.getAttendance() + "," +
                                s.getStudyHours() + "," +
                                s.getParticipation() + "," +
                                s.getBehavior() + "," +
                                s.getAssignments() + "," +
                                s.getPoints()
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // تحميل الطلاب من الملف
    public static ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Student s = new Student(
                        data[0],
                        data[1],
                        Integer.parseInt(data[2]),
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        data[5],
                        Integer.parseInt(data[6]),
                        Integer.parseInt(data[7])
                );

                students.add(s);
            }

        } catch (Exception e) {
            // إذا الملف غير موجود أول مرة البرنامج يشتغل
        }

        return students;
    }
}