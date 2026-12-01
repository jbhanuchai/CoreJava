package Polymorphism;

class Employee {
    String name;
    double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    double calculateSalary() {
        return salary;
    }
}

class Manager extends Employee {
    Manager(String name, double salary) {
        super(name, salary);
    }
    @Override
    double calculateSalary() {
        return salary + salary * 0.20;
    }
}

class Programmer extends Employee {
    Programmer(String name, double salary) {
        super(name, salary);
    }
    @Override
    double calculateSalary() {
        return salary + salary * 0.10;
    }
}

public class Q04_Employee {
    public static void main(String[] args) {
        Manager m = new Manager("Rama", 80000);
        Programmer p = new Programmer("Krishna", 60000);
        System.out.println("Manager Name: " + m.name);
        System.out.println("Manager Salary: " + m.calculateSalary());
        System.out.println("Programmer Name: " + p.name);
        System.out.println("Programmer Salary: " + p.calculateSalary());
    }
}