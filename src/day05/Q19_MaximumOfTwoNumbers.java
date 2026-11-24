package day05;

import java.util.Scanner;

public class Q19_MaximumOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        switch (Integer.compare(a,b)) {
            case 1:
                System.out.println("Maximum number: " + a);
                break;
            case -1:
                System.out.println("Maximum number: " + b);
                break;
            case 0:
                System.out.println("Both numbers are equal");
                break;
        }
    }
}

