package day06;

import java.util.Scanner;
public class Q12_SumAndAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = 0;
        System.out.println("Enter 5 numbers:");
        for (int i=1;i<=5;i++){
            int number = sc.nextInt();
            s += number;
        }
        double avg = (double)s/5;
        System.out.println("The Sum of 5 numbers is: "+s);
        System.out.println("The Average is: "+avg);
    }
}
