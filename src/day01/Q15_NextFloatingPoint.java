package day01;

public class Q15_NextFloatingPoint {
    public static void main(String[] args) {
        double n = 10.5;
        System.out.println("Next towards positive infinity: "+Math.nextUp(n));
        System.out.println("Next towards negative infinity: "+Math.nextDown(n));
    }
}
