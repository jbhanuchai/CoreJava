package ObjectsAndConstructor;
public class Q16_Shape {
    abstract static class Shape {
        abstract double calculateArea();
        abstract double calculatePerimeter();
    }
    static class Rectangle extends Shape {
        double width, height;
        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        double calculateArea() { return width * height; }
        double calculatePerimeter() { return 2 * (width + height); }
    }
    static class Circle extends Shape {
        double radius;
        Circle(double radius) { this.radius = radius; }
        double calculateArea() { return Math.PI * radius * radius; }
        double calculatePerimeter() { return 2 * Math.PI * radius; }
    }
    static class Triangle extends Shape {
        double a, b, c;
        Triangle(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }
        double calculateArea() {
            double s = calculatePerimeter() / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }
        double calculatePerimeter() { return a + b + c; }
    }
    public static void main(String[] args) {
        Shape[] shapes = {new Rectangle(10, 5), new Circle(5), new Triangle(3, 4, 5)};
        String[] names = {"Rectangle", "Circle", "Triangle"};
        for (int i = 0; i < shapes.length; i++) {
            System.out.println(names[i]);
            System.out.printf("Area: %.2f%n", shapes[i].calculateArea());
            System.out.printf("Perimeter: %.2f%n", shapes[i].calculatePerimeter());
        }
    }
}
