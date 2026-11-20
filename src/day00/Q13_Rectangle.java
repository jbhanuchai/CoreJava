package day00;

public class Q13_Rectangle {
    public static void main(String[] args) {
        double w = 5.6;
        double h = 8.5;
        double area = w*h;
        double perimeter = 2*(w+h);
        System.out.printf("Area is %.1f * %.1f = %.2f%n",w,h,area);
        System.out.printf("Perimeter is 2 * (%.1f + %.1f) = %.2f%n",w,h,perimeter);
    }
}
