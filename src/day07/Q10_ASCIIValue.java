package day07;

import java.util.Scanner;

public class Q10_ASCIIValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.nextLine().charAt(0);
        int ascii = ch;
        System.out.println("Entered character: "+ch);
        System.out.println("ASCII value of "+ch+" is: "+ascii);
    }
}