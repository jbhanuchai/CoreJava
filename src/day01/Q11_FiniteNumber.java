package day01;

import java.util.Scanner;
public class Q11_FiniteNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double n = sc.nextDouble();
        System.out.println(Double.isFinite(n));
    }
}
