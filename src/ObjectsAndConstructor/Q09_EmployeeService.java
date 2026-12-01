package ObjectsAndConstructor;
import java.time.LocalDate;
import java.time.Period;
public class Q09_EmployeeService {
    static class Employee {
        String name;
        double salary;
        LocalDate hireDate;
        Employee(String name, double salary, LocalDate hireDate) {
            this.name = name;
            this.salary = salary;
            this.hireDate = hireDate;
        }
        int calculateYearsOfService() {
            return Period.between(hireDate, LocalDate.now()).getYears();
        }
    }
    public static void main(String[] args) {
        Employee employee = new Employee("Rama", 60000, LocalDate.of(2020, 1, 15));
        System.out.println("Name: " + employee.name);
        System.out.println("Salary: " + employee.salary);
        System.out.println("Hire date: " + employee.hireDate);
        System.out.println("Years of service: " + employee.calculateYearsOfService());
    }
}
