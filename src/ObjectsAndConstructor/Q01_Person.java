package ObjectsAndConstructor;

class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
public class Q01_Person {
    public static void main(String[] args) {
        Person p1 = new Person("Bhanu", 25);
        Person p2 = new Person("Honey", 22);
        p1.display();
        p2.display();
    }
}