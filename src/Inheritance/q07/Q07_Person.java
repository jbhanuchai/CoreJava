package Inheritance.q07;

class Person {
    private String firstName, lastName;
    Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    String getFirstName() { return firstName; }
    String getLastName() { return lastName; }
}
class Employee extends Person {
    private int employeeId;
    private String jobTitle;
    Employee(String firstName, String lastName, int employeeId, String jobTitle) {
        super(firstName, lastName);
        this.employeeId = employeeId;
        this.jobTitle = jobTitle;
    }
    int getEmployeeId() { return employeeId; }
    @Override
    String getLastName() { return super.getLastName() + " (" + jobTitle + ")"; }
}
public class Q07_Person {
    public static void main(String[] args) {
        Employee employee = new Employee("John", "Smith", 101, "Developer");
        System.out.println(employee.getFirstName() + " " + employee.getLastName());
        System.out.println("Employee ID: " + employee.getEmployeeId());
    }
}
