package Interfaces.q06;

interface Drawable {
    void draw();
}
class Circle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}
class Rectangle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle");
    }
}
class Triangle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a triangle");
    }
}

public class Q06_Drawable {
    public static void main(String[] args) {
        Drawable circle = new Circle();
        circle.draw();
        Drawable rectangle = new Rectangle();
        rectangle.draw();
        Drawable triangle = new Triangle();
        triangle.draw();
    }
}
