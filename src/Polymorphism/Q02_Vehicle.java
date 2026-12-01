package Polymorphism;

class Vehicle {
    int speed;
    void speedUp() {
        speed += 5;
    }
}
class Car extends Vehicle {
    @Override
    void speedUp() {
        speed += 20;
    }
}
class Bicycle extends Vehicle {
    @Override
    void speedUp() {
        speed += 10;
    }
}
public class Q02_Vehicle {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        Car c = new Car();
        Bicycle b = new Bicycle();
        System.out.println("Initial vehicle speed: " + v.speed);
        System.out.println("Initial car speed: " + c.speed);
        System.out.println("Initial bicycle speed: " + b.speed);
        v.speedUp();
        c.speedUp();
        b.speedUp();
        System.out.println("Updated vehicle speed: " + v.speed);
        System.out.println("Updated car speed: " + c.speed);
        System.out.println("Updated bicycle speed: " + b.speed);
    }
}
