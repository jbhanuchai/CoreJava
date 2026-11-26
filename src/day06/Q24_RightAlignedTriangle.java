package day06;

import java.util.Scanner;
public class Q24_RightAlignedTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of rows: ");
        int n = sc.nextInt();
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n-i+1;j++){
                System.out.print(" ");
            }
            for (int k=1;k<=i;k++){
                System.out.print("@");
            }
            System.out.println();
        }
    }
}

