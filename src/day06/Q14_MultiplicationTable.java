package day06;


import java.util.Scanner;

public class Q14_MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number (Table to be calculated): ");
        int num = sc.nextInt();
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();
        for (int i=0;i<=n;i++){
            System.out.println(num+" X "+i+" = "+(num*i));
        }
    }
}
