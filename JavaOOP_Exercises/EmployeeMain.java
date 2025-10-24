// 6. Employee salary example


class Employee {
    private String name, jobTitle;
    private double salary;
    public Employee(String name, String jobTitle, double salary) {
        this.name = name; this.jobTitle = jobTitle; this.salary = salary;
    }
    public void updateSalary(double newSalary) { this.salary = newSalary; }
    public String toString() { return name + ", " + jobTitle + ", Salary: " + salary; }
}

public class EmployeeMain {
    public static void main(String[] args) {
        Employee e = new Employee("Alice", "Developer", 50000);
        e.updateSalary(55000);
        System.out.println(e);
    }
}