package day05;

import java.util.Scanner;

public class Q4_FloatingPointNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double n = sc.nextDouble();
        if (n==0){
            System.out.println("Zero");
        }
        else if(n>0){
            if(Math.abs(n)<1){
                System.out.println("Small positive number");
            }
            else if(Math.abs(n)>1000000){
                System.out.println("Large positive number");
            }
            else{
                System.out.println("Positive number");
            }
        }
        else{
            if(Math.abs(n)<1){
                System.out.println("Small negative number");
            }
            else if(Math.abs(n)>1000000) {
                System.out.println("Large negative number");
            }
            else{
                System.out.println("Negative number");
            }
        }
    }
}
