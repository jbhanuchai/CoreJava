package ObjectsAndConstructor;
class Employee {
    String name;
    String jobTitle;
    double salary;
    Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }
    double calculateAnnualSalary() {
        return salary * 12;
    }
    void updateSalary(double salary) {
        this.salary = salary;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Monthly Salary: " + salary);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
    }
}
public class Q06_Employee {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rama", "Software Developer", 5000);
        System.out.println("Original employee details:");
        e1.display();
        e1.updateSalary(6000);
        System.out.println("Updated employee details:");
        e1.display();
    }
}