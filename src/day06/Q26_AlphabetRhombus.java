package day06;

import java.util.Scanner;
public class Q26_AlphabetRhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of rows: ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<i;k++){
                System.out.print((char)('A'+k));
            }
            for(int l=i-2;l>=0;l--){
                System.out.print((char)('A'+l));
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<i;k++){
                System.out.print((char)('A'+k));
            }
            for(int l=i-2;l>=0;l--){
                System.out.print((char) ('A'+l));
            }
            System.out.println();
        }
    }
}

