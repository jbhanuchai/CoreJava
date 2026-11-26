package day07;

import java.util.Scanner;
public class Q01_FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();
        int f = 0;
        int s = 1;
        for(int i=1;i<=n;i++){
            System.out.print(f + " ");
            int next = f + s;
            f = s;
            s = next;
        }
    }
}

