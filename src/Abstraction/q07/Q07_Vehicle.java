package Abstraction.q07;

abstract class Vehicle {
    abstract void startEngine();
    abstract void stopEngine();
}
class Car extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Car engine starts with a key");
    }
    @Override
    public void stopEngine() {
        System.out.println("Car engine stops");
    }
}
class Motorcycle extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine starts with a starter");
    }
    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stops");
    }
}

public class Q07_Vehicle {
    public static void main(String[] args) {
        Vehicle car = new Car();
        car.startEngine();
        car.stopEngine();
        Vehicle motorcycle = new Motorcycle();
        motorcycle.startEngine();
        motorcycle.stopEngine();
    }
}
