package Inheritance.q08;

class Shape {
    double getPerimeter() { return 0; }
    double getArea() { return 0; }
}
class Circle extends Shape {
    private double radius;
    Circle(double radius) { this.radius = radius; }
    @Override
    double getPerimeter() { return 2 * Math.PI * radius; }
    @Override
    double getArea() { return Math.PI * radius * radius; }
}
public class Q08_Shape {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        System.out.printf("Perimeter: %.2f%n", circle.getPerimeter());
        System.out.printf("Area: %.2f%n", circle.getArea());
    }
}
