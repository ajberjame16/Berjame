// 23. Course and OnlineCourse

class Course {
    String name, instructor;
    int credits;
    public Course(String name, String instructor, int credits) {
        this.name = name; this.instructor = instructor; this.credits = credits;
    }
    public void display() {
        System.out.println(name + " by " + instructor + ", " + credits + " credits");
    }
}
class OnlineCourse extends Course {
    String platform;
    int duration;
    public OnlineCourse(String name, String instructor, int credits, String platform, int duration) {
        super(name, instructor, credits); this.platform = platform; this.duration = duration;
    }
    public void display() {
        super.display();
        System.out.println("Platform: " + platform + ", Duration: " + duration + "h");
    }
    public boolean isEligibleForCertificate() { return duration >= 10; }
}

public class CourseMain {
    public static void main(String[] args) {
        OnlineCourse oc = new OnlineCourse("Java", "Dr. Lee", 3, "Udemy", 20);
        oc.display();
        System.out.println("Eligible for certificate: " + oc.isEligibleForCertificate());
    }
}
