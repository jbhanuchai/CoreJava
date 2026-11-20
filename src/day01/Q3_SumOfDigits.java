package day01;

import java.util.Scanner;
public class Q3_SumOfDigits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input an integer between 0 and 1000: ");
        int n = sc.nextInt();
        if(n>=0 && n<=1000){
            int temp = n;
            int sum = 0;
            while(temp>0){
                int d = temp%10;
                sum = sum+d;
                temp = temp/10;
            }
            System.out.println("The sum of all digits in "+n+" is "+sum);
        }
        else{
            System.out.println("Please enter the number between 0 and 1000");
        }
    }
}
