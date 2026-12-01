package ObjectsAndConstructor;
class Dog {
    String name;
    String breed;
    Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }
    void setName(String name) {
        this.name = name;
    }
    void setBreed(String breed) {
        this.breed = breed;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
    }
}
public class Q02_Dog {
    public static void main(String[] args) {
        Dog d1 = new Dog("Tommy", "Labrador");
        Dog d2 = new Dog("Bruno", "Beagle");
        System.out.println("Original values:");
        d1.display();
        d2.display();
        d1.setName("Max");
        d1.setBreed("Golden Retriever");
        d2.setName("Rocky");
        d2.setBreed("German Shepherd");
        System.out.println("Updated values:");
        d1.display();
        d2.display();
    }
}