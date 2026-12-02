package Encapsulation;

class Rectangle {
    private double length;
    private double width;
    public double getLength() {
        return length;
    }
    public void setLength(double length) {
        this.length = length;
    }
    public double getWidth() {
        return width;
    }
    public void setWidth(double width) {
        this.width = width;
    }
}
public class Q03_Rectangle {
    public static void main(String[] args) {
        Rectangle obj = new Rectangle();
        obj.setLength(10.0);
        obj.setWidth(5.0);
        System.out.println("Length: " + obj.getLength());
        System.out.println("Width: " + obj.getWidth());
    }
}
