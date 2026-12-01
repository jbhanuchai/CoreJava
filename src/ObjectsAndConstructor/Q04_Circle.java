package ObjectsAndConstructor;

class Circle {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    double getRadius() {
        return radius;
    }
    void setRadius() {
        this.radius = 10;
    }
    double calculateArea() {
        return Math.PI * radius * radius;
    }
    double calculateCircumference() {
        return 2 * Math.PI * radius;
    }
}
public class Q04_Circle {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        System.out.println("Original radius: " + c.getRadius());
        System.out.printf("Area: %.2f%n", c.calculateArea());
        System.out.printf("Circumference: %.2f%n", c.calculateCircumference());
        c.setRadius();
        System.out.println("Updated radius: " + c.getRadius());
        System.out.printf("Area: %.2f%n", c.calculateArea());
        System.out.printf("Circumference: %.2f%n", c.calculateCircumference());
    }
}
