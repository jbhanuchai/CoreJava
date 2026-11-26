package day06;


import java.util.Scanner;

public class Q11_SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int s = 0;
        System.out.println("The first "+n+" natural numbers are:");
        for (int i=1;i<=n;i++){
            System.out.println(i);
            s = s+i;
        }
        System.out.println("The Sum of Natural Number upto "+n+" terms: "+s);
    }
}

