package day01;

import java.util.Scanner;
public class Q9_ArithmeticOperations {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input 1st integer: ");
        int a = sc.nextInt();
        System.out.print("Input 2nd integer: ");
        int b = sc.nextInt();
        System.out.println("Sum of two integers: "+(a+b));
        System.out.println("Difference of two integers: "+(a-b));
        System.out.println("Product of two integers: "+(a*b));
        System.out.println("Average of two integers: "+(double)((a+b)/2));
        System.out.println("Distance of two integers: "+Math.abs(a-b));
        System.out.println("Max integers: "+Math.max(a,b));
        System.out.println("Min integers: "+Math.min(a,b));
    }
}
