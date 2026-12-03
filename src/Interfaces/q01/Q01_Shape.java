package Interfaces.q01;

interface Shape {
    double getArea();
}
class Rectangle implements Shape {
    private double width, height;
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    @Override
    public double getArea() {
        return width*height;
    }
}
class Circle implements Shape {
    private double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public double getArea() {
        return Math.PI*radius*radius;
    }
}
class Triangle implements Shape {
    private double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    public double getArea() {
        return base*height/2;
    }
}

public class Q01_Shape {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(4, 5);
        System.out.printf("Rectangle getArea: %.2f%n", rectangle.getArea());
        Shape circle = new Circle(5);
        System.out.printf("Circle getArea: %.2f%n", circle.getArea());
        Shape triangle = new Triangle(4, 6);
        System.out.printf("Triangle getArea: %.2f%n", triangle.getArea());
    }
}
