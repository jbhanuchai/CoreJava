package Polymorphism;

class Shape {
    double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    double calculateArea() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base;
    double height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}

public class Q03_Shape {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        Rectangle r = new Rectangle(10, 5);
        Triangle t = new Triangle(6, 4);
        System.out.printf("Area of Circle: %.2f%n", c.calculateArea());
        System.out.printf("Area of Rectangle: %.2f%n", r.calculateArea());
        System.out.printf("Area of Triangle: %.2f%n", t.calculateArea());
    }
}