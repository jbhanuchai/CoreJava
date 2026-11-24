package day05;

import java.util.Scanner;

public class Q6_CompareFloatingPoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter floating point number: ");
        double a = sc.nextDouble();
        System.out.print("Enter floating point another number: ");
        double b = sc.nextDouble();
        if(Math.round(a*1000)==Math.round(b*1000)){
            System.out.println("They are the same");
        }
        else {
            System.out.println("They are different");
        }
    }
}
