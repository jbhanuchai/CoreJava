package Inheritance.q06;

class Animal {
    void move() { System.out.println("Animal moves"); }
}
class Cheetah extends Animal {
    @Override
    void move() { System.out.println("Cheetah runs"); }
}
public class Q06_Animal {
    public static void main(String[] args) {
        new Animal().move();
        new Cheetah().move();
    }
}
