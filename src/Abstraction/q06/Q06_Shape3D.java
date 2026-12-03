package Abstraction.q06;

abstract class Shape3D {
    abstract double calculateVolume();
    abstract double calculateSurfaceArea();
}
class Sphere extends Shape3D {
    private double radius;
    Sphere(double radius) {
        this.radius = radius;
    }
    @Override
    public double calculateVolume() {
        return 4.0/3*Math.PI*Math.pow(radius,3);
    }
    @Override
    public double calculateSurfaceArea() {
        return 4*Math.PI*radius*radius;
    }
}
class Cube extends Shape3D {
    private double side;
    Cube(double side) {
        this.side = side;
    }
    @Override
    public double calculateVolume() {
        return side*side*side;
    }
    @Override
    public double calculateSurfaceArea() {
        return 6*side*side;
    }
}

public class Q06_Shape3D {
    public static void main(String[] args) {
        Shape3D sphere = new Sphere(5);
        System.out.printf("Sphere calculateVolume: %.2f%n", sphere.calculateVolume());
        System.out.printf("Sphere calculateSurfaceArea: %.2f%n", sphere.calculateSurfaceArea());
        Shape3D cube = new Cube(4);
        System.out.printf("Cube calculateVolume: %.2f%n", cube.calculateVolume());
        System.out.printf("Cube calculateSurfaceArea: %.2f%n", cube.calculateSurfaceArea());
    }
}
