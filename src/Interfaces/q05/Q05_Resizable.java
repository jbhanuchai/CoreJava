package Interfaces.q05;

interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}
class Rectangle implements Resizable {
    private int width = 10, height = 5;
    public void resizeWidth(int width) { this.width = width; }
    public void resizeHeight(int height) { this.height = height; }
    public void display() { System.out.println("Width: " + width + ", Height: " + height); }
}
public class Q05_Resizable {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        rectangle.display();
        rectangle.resizeWidth(20);
        rectangle.resizeHeight(15);
        rectangle.display();
    }
}
