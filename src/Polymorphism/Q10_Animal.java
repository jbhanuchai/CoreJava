package Polymorphism;
class Animal10 {
    void eat() {
        System.out.println("Animal eats food");
    }
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
class Lion extends Animal10 {
    @Override
    void eat() {
        System.out.println("Lion eats meat");
    }
    @Override
    void sound() {
        System.out.println("Lion roars");
    }
}
class Tiger extends Animal10 {
    @Override
    void eat() {
        System.out.println("Tiger eats meat");
    }
    @Override
    void sound() {
        System.out.println("Tiger growls");
    }
}
class Panther extends Animal10 {
    @Override
    void eat() {
        System.out.println("Panther eats meat");
    }
    @Override
    void sound() {
        System.out.println("Panther growls");
    }
}
public class Q10_Animal {
    public static void main(String[] args) {
        Animal10 a = new Animal10();
        a.eat();
        a.sound();
        Lion b = new Lion();
        b.eat();
        b.sound();
        Tiger c = new Tiger();
        c.eat();
        c.sound();
        Panther d = new Panther();
        d.eat();
        d.sound();
    }
}
