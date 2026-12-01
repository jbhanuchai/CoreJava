package Inheritance.q10;

class Employee {
    private String name, address, jobTitle;
    private double salary;
    Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }
    double getSalary() { return salary; }
    double calculateBonus() { return 0; }
    String generatePerformanceReport() { return name + ": " + jobTitle; }
    void manageProject() { System.out.println("Working on project"); }
    void display() {
        System.out.println(name + " | " + address + " | " + jobTitle);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println(generatePerformanceReport());
        manageProject();
    }
}
class Manager extends Employee {
    Manager(String name, String address, double salary) {
        super(name, address, salary, "Manager");
    }
    @Override
    double calculateBonus() { return getSalary() * 0.15; }
    @Override
    String generatePerformanceReport() { return super.generatePerformanceReport() + " - Reviews team performance"; }
    @Override
    void manageProject() { System.out.println("Manages project and team"); }
}
class Developer extends Employee {
    Developer(String name, String address, double salary) {
        super(name, address, salary, "Developer");
    }
    @Override
    double calculateBonus() { return getSalary() * 0.1; }
    @Override
    String generatePerformanceReport() { return super.generatePerformanceReport() + " - Reviews software development work"; }
    @Override
    void manageProject() { System.out.println("Develops project features"); }
}
class Programmer extends Employee {
    Programmer(String name, String address, double salary) {
        super(name, address, salary, "Programmer");
    }
    @Override
    double calculateBonus() { return getSalary() * 0.08; }
    @Override
    String generatePerformanceReport() { return super.generatePerformanceReport() + " - Reviews coding and testing work"; }
    @Override
    void manageProject() { System.out.println("Implements and tests code"); }
}
public class Q10_EmployeeHierarchy {
    public static void main(String[] args) {
        Manager manager = new Manager("John", "Dallas", 90000);
        Developer developer = new Developer("Alice", "Norman", 80000);
        Programmer programmer = new Programmer("Bob", "Austin", 70000);
        manager.display();
        developer.display();
        programmer.display();
    }
}
