package Inheritance.q02;

class Vehicle {
    void drive() { System.out.println("Driving a vehicle"); }
}
class Car extends Vehicle {
    @Override
    void drive() { System.out.println("Repairing a car"); }
}
public class Q02_Vehicle {
    public static void main(String[] args) {
        new Vehicle().drive();
        new Car().drive();
    }
}
