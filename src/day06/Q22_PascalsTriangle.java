package day06;

import java.util.Scanner;

public class Q22_PascalsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input num of rows: ");
        int n = sc.nextInt();
        for (int i=0;i<n;i++) {
            for (int k=0;k<n-i-1;k++) {
                System.out.print(" ");
            }
            int num = 1;
            for (int j=0;j<=i;j++) {
                System.out.print(num+" ");
                num = num*(i-j)/(j+1);
            }
            System.out.println();
        }
    }
}

