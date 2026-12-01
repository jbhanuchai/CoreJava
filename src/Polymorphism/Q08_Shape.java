package Polymorphism;
class Shape08 {
    void draw() {
        System.out.println("Drawing a shape");
    }
    double calculateArea() {
        return 0;
    }
}
class Circle08 extends Shape08 {
    double radius;
    Circle08(double radius) {
        this.radius = radius;
    }
    @Override
    void draw() {
        System.out.println("  ***  \n *   * \n*     *\n *   * \n  ***  ");
    }
    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}
class Square extends Shape08 {
    double side;
    Square(double side) {
        this.side = side;
    }
    @Override
    void draw() {
        System.out.println("*****\n*   *\n*   *\n*****");
    }
    @Override
    double calculateArea() {
        return side * side;
    }
}
class Triangle08 extends Shape08 {
    double base, height;
    Triangle08(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    void draw() {
        System.out.println("  *  \n * * \n*****");
    }
    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}
public class Q08_Shape {
    public static void main(String[] args) {
        Circle08 c = new Circle08(5);
        Square s = new Square(4);
        Triangle08 t = new Triangle08(6, 4);
        c.draw();
        System.out.printf("Circle Area: %.2f%n", c.calculateArea());
        s.draw();
        System.out.printf("Square Area: %.2f%n", s.calculateArea());
        t.draw();
        System.out.printf("Triangle Area: %.2f%n", t.calculateArea());
    }
}
