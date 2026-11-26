package day07;

import java.util.Scanner;
public class Q03_PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n;
        long r = 0;
        while(n>0){
            int digit=n%10;
            r = r*10+digit;
            n = n/10;
        }
        if (temp==r) {
            System.out.println(temp + " is a palindrome number");
        } else {
            System.out.println(temp+" is not a palindrome number");
        }
    }
}

