package Abstraction.q10;

abstract class Shape2D {
    abstract void draw();
    abstract void resize(double factor);
}
class Rectangle extends Shape2D {
    private double width = 5;
    private double height = 5;
    public void draw() { System.out.println("Drawing Rectangle: " + width + ", " + height ); }
    public void resize(double factor) {
        width *= factor;
        height *= factor;
    }
}
class Circle extends Shape2D {
    private double radius = 5;
    public void draw() { System.out.println("Drawing Circle: " + radius ); }
    public void resize(double factor) {
        radius *= factor;
    }
}

public class Q10_Shape2D {
    public static void main(String[] args) {
        Shape2D rectangle = new Rectangle();
        Shape2D circle = new Circle();
        rectangle.draw();
        rectangle.resize(2);
        rectangle.draw();
        circle.draw();
        circle.resize(2);
        circle.draw();
    }
}
