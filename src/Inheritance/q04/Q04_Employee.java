package Inheritance.q04;

class Employee {
    private double salary;
    Employee(double salary) { this.salary = salary; }
    void work() { System.out.println("Employee is working"); }
    double getSalary() { return salary; }
}
class HRManager extends Employee {
    HRManager(double salary) { super(salary); }
    @Override
    void work() { System.out.println("Managing employees"); }
    void addEmployee() { System.out.println("New employee added"); }
}
public class Q04_Employee {
    public static void main(String[] args) {
        HRManager manager = new HRManager(60000);
        manager.work();
        System.out.println("Salary: " + manager.getSalary());
        manager.addEmployee();
    }
}
