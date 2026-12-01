package Polymorphism;

class Animal {
    void Sound() {
        System.out.println("Animal makes a sound");
    }
}
class Bird extends Animal {
    @Override
    void Sound() {
        System.out.println("Bird chirps");
    }
}
class Cat extends Animal {
    @Override
    void Sound() {
        System.out.println("Cat meows");
    }
}
public class Q01_Animal {
    public static void main(String[] args) {
        Animal a = new Animal();
        Bird b = new Bird();
        Cat c = new Cat();
        a.Sound();
        b.Sound();
        c.Sound();
    }
}