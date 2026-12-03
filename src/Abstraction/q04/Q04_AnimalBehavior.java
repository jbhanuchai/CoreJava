package Abstraction.q04;

abstract class Animal {
    abstract void eat();
    abstract void sleep();
}
class Lion extends Animal {
    @Override
    public void eat() {
        System.out.println("Lion eats meat");
    }
    @Override
    public void sleep() {
        System.out.println("Lion sleeps in the shade");
    }
}
class Tiger extends Animal {
    @Override
    public void eat() {
        System.out.println("Tiger hunts prey");
    }
    @Override
    public void sleep() {
        System.out.println("Tiger sleeps in the forest");
    }
}
class Deer extends Animal {
    @Override
    public void eat() {
        System.out.println("Deer eats grass");
    }
    @Override
    public void sleep() {
        System.out.println("Deer sleeps in a sheltered area");
    }
}

public class Q04_AnimalBehavior {
    public static void main(String[] args) {
        Animal lion = new Lion();
        lion.eat();
        lion.sleep();
        Animal tiger = new Tiger();
        tiger.eat();
        tiger.sleep();
        Animal deer = new Deer();
        deer.eat();
        deer.sleep();
    }
}
