package Inheritance.q01;

class Animal {
    void makeSound() { System.out.println("Animal makes a sound"); }
}
class Cat extends Animal {
    @Override
    void makeSound() { System.out.println("Cat barks"); }
}
public class Q01_Animal {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.makeSound();
        Cat cat = new Cat();
        cat.makeSound();
    }
}
