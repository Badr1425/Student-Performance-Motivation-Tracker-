public class Teacher extends User {

    public Teacher(String name, String id) {
        super(name, id);
    }

    @Override
    public String getRole() {
        return "Teacher";
    }
}