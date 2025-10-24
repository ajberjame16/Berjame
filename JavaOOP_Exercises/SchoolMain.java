// 14. School example
import java.util.*;
class School {
    private List<String> students = new ArrayList<>();
    private List<String> teachers = new ArrayList<>();
    private List<String> classes = new ArrayList<>();
    public void addStudent(String s) { students.add(s); }
    public void removeStudent(String s) { students.remove(s); }
    public void addTeacher(String t) { teachers.add(t); }
    public void removeTeacher(String t) { teachers.remove(t); }
    public void createClass(String c) { classes.add(c); }
}

public class SchoolMain {
    public static void main(String[] args) {
        School s = new School();
        s.addStudent("Alice");
        s.addTeacher("Mr. Smith");
        s.createClass("Math");
        s.removeStudent("Alice");
        s.removeTeacher("Mr. Smith");
    }
}