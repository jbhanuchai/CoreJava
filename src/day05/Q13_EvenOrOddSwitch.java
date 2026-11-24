package day05;

import java.util.Scanner;

public class Q13_EvenOrOddSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        switch (number % 2) {
            case 0:
                System.out.println("Even number");
                break;
            default:
                System.out.println("Odd number");
        }
    }
}
