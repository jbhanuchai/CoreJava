package Polymorphism;
class Shape06 {
    double getArea() {
        return 0;
    }
    double getPerimeter() {
        return 0;
    }
}
class Circle06 extends Shape06 {
    double radius;
    Circle06(double radius) {
        this.radius = radius;
    }
    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
class Rectangle06 extends Shape06 {
    double length, width;
    Rectangle06(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    double getArea() {
        return length * width;
    }
    @Override
    double getPerimeter() {
        return 2 * (length + width);
    }
}
class Triangle06 extends Shape06 {
    double a, b, c;
    Triangle06(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    @Override
    double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    @Override
    double getPerimeter() {
        return a + b + c;
    }
}
public class Q06_Shape {
    public static void main(String[] args) {
        Circle06 c = new Circle06(5);
        Rectangle06 r = new Rectangle06(10, 5);
        Triangle06 t = new Triangle06(3, 4, 5);
        System.out.printf("Circle Area: %.2f%n", c.getArea());
        System.out.printf("Circle Perimeter: %.2f%n", c.getPerimeter());
        System.out.printf("Rectangle Area: %.2f%n", r.getArea());
        System.out.printf("Rectangle Perimeter: %.2f%n", r.getPerimeter());
        System.out.printf("Triangle Area: %.2f%n", t.getArea());
        System.out.printf("Triangle Perimeter: %.2f%n", t.getPerimeter());
    }
}
