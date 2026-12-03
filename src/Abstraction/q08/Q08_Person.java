package Abstraction.q08;

abstract class Person {
    abstract void eat();
    abstract void exercise();
}
class Athlete extends Person {
    @Override
    public void eat() {
        System.out.println("Athlete eats balanced meals");
    }
    @Override
    public void exercise() {
        System.out.println("Athlete exercises daily");
    }
}
class LazyPerson extends Person {
    @Override
    public void eat() {
        System.out.println("Lazy person eats snacks");
    }
    @Override
    public void exercise() {
        System.out.println("Lazy person rarely exercises");
    }
}

public class Q08_Person {
    public static void main(String[] args) {
        Person athlete = new Athlete();
        athlete.eat();
        athlete.exercise();
        Person lazyPerson = new LazyPerson();
        lazyPerson.eat();
        lazyPerson.exercise();
    }
}
