package day06;


import java.util.Scanner;

public class Q15_SumOfOddNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of terms is: ");
        int n = sc.nextInt();
        int s = 0;
        System.out.println("The odd numbers are:");
        for (int i=1;i<=n;i++){
            int odd = 2*i-1;
            System.out.println(odd);
            s += odd;
        }
        System.out.println("The s of odd Natural Number upto " +n+" terms is: "+s);
    }
}
