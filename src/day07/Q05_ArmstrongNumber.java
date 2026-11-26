package day07;

import java.util.Scanner;
public class Q05_ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        int temp = n;
        int cnt = 0;
        long sum = 0;
        do{
            cnt++;
            temp = temp / 10;
        } while(temp != 0);
        while(n>0){
            int digit = n%10;
            sum = sum+(long)Math.pow(digit,cnt);
            n = n/10;
        }
        if (original==sum) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is not an Armstrong number");
        }
    }
}
