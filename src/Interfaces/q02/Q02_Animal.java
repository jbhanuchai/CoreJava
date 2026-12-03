package Interfaces.q02;

interface Animal {
    void bark();
}
class Dog implements Animal {
    @Override
    public void bark() {
        System.out.println("Dog is barking");
    }
}

public class Q02_Animal {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.bark();
    }
}
