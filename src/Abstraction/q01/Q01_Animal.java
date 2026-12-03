package Abstraction.q01;

abstract class Animal {
    abstract void sound();
}
class Lion extends Animal {
    @Override
    public void sound() {
        System.out.println("Lion roars");
    }
}
class Tiger extends Animal {
    @Override
    public void sound() {
        System.out.println("Tiger growls");
    }
}

public class Q01_Animal {
    public static void main(String[] args) {
        Animal lion = new Lion();
        lion.sound();
        Animal tiger = new Tiger();
        tiger.sound();
    }
}
