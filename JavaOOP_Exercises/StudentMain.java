// 10. Student courses example
import java.util.*;

class Student {
    private String name, grade;
    private List<String> courses = new ArrayList<>();
    public Student(String name, String grade) { this.name = name; this.grade = grade; }
    public void addCourse(String course) { courses.add(course); }
    public void removeCourse(String course) { courses.remove(course); }
    public List<String> getCourses() { return courses; }
}


public class StudentMain {
    public static void main(String[] args) {
        Student s = new Student("Alice", "A");
        s.addCourse("Math");
        s.addCourse("Science");
        s.removeCourse("Math");
        System.out.println(s.getCourses());
    }
}
