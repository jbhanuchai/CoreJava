package day06;

import java.util.Scanner;
public class Q27_NumberSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a n: ");
        int n = sc.nextInt();
        if(n>0){
            System.out.println("n is positive");
        }
        else if(n<0){
            System.out.println("n is negative");
        }
        else{
            System.out.println("n is zero");
        }
    }
}
