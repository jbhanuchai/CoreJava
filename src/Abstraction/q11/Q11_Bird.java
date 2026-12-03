package Abstraction.q11;

abstract class Bird {
    abstract void fly();
    abstract void makeSound();
}
class Eagle extends Bird {
    @Override
    public void fly() {
        System.out.println("Eagle soars high");
    }
    @Override
    public void makeSound() {
        System.out.println("Eagle whistles");
    }
}
class Hawk extends Bird {
    @Override
    public void fly() {
        System.out.println("Hawk glides through the air");
    }
    @Override
    public void makeSound() {
        System.out.println("Hawk screeches");
    }
}

public class Q11_Bird {
    public static void main(String[] args) {
        Bird eagle = new Eagle();
        eagle.fly();
        eagle.makeSound();
        Bird hawk = new Hawk();
        hawk.fly();
        hawk.makeSound();
    }
}
