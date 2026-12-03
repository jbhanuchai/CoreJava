package Abstraction.q12;

abstract class GeometricShape {
    abstract double area();
    abstract double perimeter();
}
class Triangle extends GeometricShape {
    private double a, b, c;
    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    @Override
    public double area() {
        return Math.sqrt((a+b+c)/2 * ((a+b+c)/2-a) * ((a+b+c)/2-b) * ((a+b+c)/2-c));
    }
    @Override
    public double perimeter() {
        return a+b+c;
    }
}
class Square extends GeometricShape {
    private double side;
    Square(double side) {
        this.side = side;
    }
    @Override
    public double area() {
        return side*side;
    }
    @Override
    public double perimeter() {
        return 4*side;
    }
}

public class Q12_GeometricShape {
    public static void main(String[] args) {
        GeometricShape triangle = new Triangle(3, 4, 5);
        System.out.printf("Triangle area: %.2f%n", triangle.area());
        System.out.printf("Triangle perimeter: %.2f%n", triangle.perimeter());
        GeometricShape square = new Square(5);
        System.out.printf("Square area: %.2f%n", square.area());
        System.out.printf("Square perimeter: %.2f%n", square.perimeter());
    }
}
