package Abstraction.q05;

abstract class Employee {
    abstract double calculateSalary();
    abstract void displayInfo();
}
class Manager extends Employee {
    private double salary = 6000, bonus = 1000;
    public double calculateSalary() { return salary + bonus; }
    public void displayInfo() { System.out.println("Manager salary: " + calculateSalary()); }
}
class Programmer extends Employee {
    private double hourlyRate = 40, hours = 160;
    public double calculateSalary() { return hourlyRate * hours; }
    public void displayInfo() { System.out.println("Programmer salary: " + calculateSalary()); }
}
public class Q05_Employee {
    public static void main(String[] args) {
        Employee manager = new Manager();
        Employee programmer = new Programmer();
        manager.displayInfo();
        programmer.displayInfo();
    }
}
