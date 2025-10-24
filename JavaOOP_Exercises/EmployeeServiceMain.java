// 9. Employee with years of service
import java.time.*;

class EmployeeService {
    private String name;
    private double salary;
    private LocalDate hireDate;
    public EmployeeService(String name, double salary, LocalDate hireDate) {
        this.name = name; this.salary = salary; this.hireDate = hireDate;
    }
    public int getYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }
}
public class EmployeeServiceMain {
    public static void main(String[] args) {
        EmployeeService e = new EmployeeService("Bob", 40000, LocalDate.of(2015, 5, 1));
        System.out.println("Years of Service: " + e.getYearsOfService());
    }
}
