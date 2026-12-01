package Inheritance.q09;

class Vehicle {
    private String make, model, fuelType;
    private int year;
    private double fuelEfficiency, maxSpeed;
    Vehicle(String make, String model, int year, String fuelType, double fuelEfficiency, double maxSpeed) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
        this.fuelEfficiency = fuelEfficiency;
        this.maxSpeed = maxSpeed;
    }
    double calculateFuelEfficiency() { return fuelEfficiency; }
    double calculateDistanceTraveled(double fuel) { return fuel * calculateFuelEfficiency(); }
    double getMaxSpeed() { return maxSpeed; }
    void display() {
        System.out.println(year + " " + make + " " + model + " (" + fuelType + ")");
        System.out.println("Fuel efficiency: " + calculateFuelEfficiency() + " km/L");
        System.out.println("Distance with 10 L: " + calculateDistanceTraveled(10) + " km");
        System.out.println("Maximum speed: " + getMaxSpeed() + " km/h");
    }
}
class Truck extends Vehicle {
    Truck(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType, 6, 120);
    }
}
class Car extends Vehicle {
    Car(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType, 15, 180);
    }
}
class Motorcycle extends Vehicle {
    Motorcycle(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType, 25, 160);
    }
}
public class Q09_VehicleHierarchy {
    public static void main(String[] args) {
        Truck truck = new Truck("Ford", "F-150", 2024, "Diesel");
        Car car = new Car("Toyota", "Camry", 2024, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", "CB500", 2024, "Petrol");
        truck.display();
        car.display();
        motorcycle.display();
    }
}
