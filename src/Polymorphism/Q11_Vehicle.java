package Polymorphism;
class Vehicle11 {
    void startEngine() {
        System.out.println("Vehicle engine starts");
    }
    void stopEngine() {
        System.out.println("Vehicle engine stops");
    }
}
class Car11 extends Vehicle11 {
    @Override
    void startEngine() {
        System.out.println("Car engine starts with a push button");
    }
    @Override
    void stopEngine() {
        System.out.println("Car engine stops with a push button");
    }
}
class Motorcycle extends Vehicle11 {
    @Override
    void startEngine() {
        System.out.println("Motorcycle engine starts with a starter switch");
    }
    @Override
    void stopEngine() {
        System.out.println("Motorcycle engine stops with a kill switch");
    }
}
public class Q11_Vehicle {
    public static void main(String[] args) {
        Vehicle11 a = new Vehicle11();
        a.startEngine();
        a.stopEngine();
        Car11 b = new Car11();
        b.startEngine();
        b.stopEngine();
        Motorcycle c = new Motorcycle();
        c.startEngine();
        c.stopEngine();
    }
}
