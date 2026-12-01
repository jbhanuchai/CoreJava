package ObjectsAndConstructor;
class TrafficLight {
    String color;
    int duration;
    TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }
    void changeColor(String color) {
        this.color = color;
    }
    boolean isRed() {
        return color.equalsIgnoreCase("Red");
    }
    boolean isGreen() {
        return color.equalsIgnoreCase("Green");
    }
}
public class Q08_TrafficLight {
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("Red", 30);
        System.out.println("Color: " + light.color + ", Duration: " + light.duration + " seconds");
        System.out.println("Is red: " + light.isRed());
        light.changeColor("Green");
        System.out.println("Updated color: " + light.color);
        System.out.println("Is green: " + light.isGreen());
    }
}
