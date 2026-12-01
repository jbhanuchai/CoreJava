package Polymorphism;
class Shape12 {
    void draw() {
        System.out.println("Drawing a shape");
    }
    double calculateArea() {
        return 0;
    }
}
class Circle12 extends Shape12 {
    double radius;
    Circle12(double radius) {
        this.radius = radius;
    }
    @Override
    void draw() {
        System.out.println("  ***  \n *   * \n*     *\n *   * \n  ***  ");
    }
    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}
class Cylinder extends Shape12 {
    double radius, height;
    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
    @Override
    void draw() {
        System.out.println("  _____  \n /     \\ \n|       |\n|       |\n \\_____/ ");
    }
    @Override
    double calculateArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
}
public class Q12_Shape {
    public static void main(String[] args) {
        Circle12 c = new Circle12(5);
        Cylinder cy = new Cylinder(5, 10);
        c.draw();
        System.out.printf("Circle Area: %.2f%n", c.calculateArea());
        cy.draw();
        System.out.printf("Cylinder Surface Area: %.2f%n", cy.calculateArea());
    }
}
