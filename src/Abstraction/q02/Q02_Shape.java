package Abstraction.q02;

abstract class Shape {
    abstract double calculateArea();
    abstract double calculatePerimeter();
}
class Circle extends Shape {
    private double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public double calculateArea() {
        return Math.PI*radius*radius;
    }
    @Override
    public double calculatePerimeter() {
        return 2*Math.PI*radius;
    }
}
class Triangle extends Shape {
    private double a, b, c;
    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    @Override
    public double calculateArea() {
        return Math.sqrt((a+b+c)/2 * ((a+b+c)/2-a) * ((a+b+c)/2-b) * ((a+b+c)/2-c));
    }
    @Override
    public double calculatePerimeter() {
        return a+b+c;
    }
}

public class Q02_Shape {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        System.out.printf("Circle calculateArea: %.2f%n", circle.calculateArea());
        System.out.printf("Circle calculatePerimeter: %.2f%n", circle.calculatePerimeter());
        Shape triangle = new Triangle(3, 4, 5);
        System.out.printf("Triangle calculateArea: %.2f%n", triangle.calculateArea());
        System.out.printf("Triangle calculatePerimeter: %.2f%n", triangle.calculatePerimeter());
    }
}
