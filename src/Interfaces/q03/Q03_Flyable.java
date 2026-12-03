package Interfaces.q03;

interface Flyable {
    void fly_obj();
}
class Spacecraft implements Flyable {
    @Override
    public void fly_obj() {
        System.out.println("Spacecraft flies in space");
    }
}
class Airplane implements Flyable {
    @Override
    public void fly_obj() {
        System.out.println("Airplane flies with wings");
    }
}
class Helicopter implements Flyable {
    @Override
    public void fly_obj() {
        System.out.println("Helicopter flies with rotors");
    }
}

public class Q03_Flyable {
    public static void main(String[] args) {
        Flyable spacecraft = new Spacecraft();
        spacecraft.fly_obj();
        Flyable airplane = new Airplane();
        airplane.fly_obj();
        Flyable helicopter = new Helicopter();
        helicopter.fly_obj();
    }
}
