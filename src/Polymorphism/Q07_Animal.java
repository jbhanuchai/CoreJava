package Polymorphism;
class Animal07 {
    void move() {
        System.out.println("Animal moves");
    }
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}
class Bird07 extends Animal07 {
    @Override
    void move() {
        System.out.println("Bird flies");
    }
    @Override
    void makeSound() {
        System.out.println("Bird chirps");
    }
}
class Panthera extends Animal07 {
    @Override
    void move() {
        System.out.println("Panthera walks and runs");
    }
    @Override
    void makeSound() {
        System.out.println("Panthera roars");
    }
}
public class Q07_Animal {
    public static void main(String[] args) {
        Animal07 a = new Animal07();
        a.move();
        a.makeSound();
        Bird07 b = new Bird07();
        b.move();
        b.makeSound();
        Panthera c = new Panthera();
        c.move();
        c.makeSound();
    }
}
