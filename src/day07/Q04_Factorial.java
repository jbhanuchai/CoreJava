package day07;

import java.util.Scanner;
public class Q04_Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long fact = 1;
        if(n<0){
            System.out.println("fact is not defined for negative numbers");
        }
        else if(n>20){
            System.out.println("Number is too large for long data type");
        } 
        else{
            for(int i=n;i>=1;i--){
                fact = fact*i;
            }
            System.out.println("fact of "+n+" is "+fact);
        }
    }
}

