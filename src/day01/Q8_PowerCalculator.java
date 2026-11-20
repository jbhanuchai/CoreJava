package day01;

import java.util.Scanner;

public class Q8_PowerCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.printf("Square: %.2f%n", (double)(n*n));
        System.out.printf("Cube: %.2f%n", (double)(n*n*n));
        System.out.printf("Fourth Power: %.2f%n",(double)(n*n*n*n));
    }
}
