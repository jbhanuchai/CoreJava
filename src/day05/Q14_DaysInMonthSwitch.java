package day05;

import java.util.Scanner;

public class Q14_DaysInMonthSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month number: ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("The month has 31 days");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("The month has 30 days");
                break;
            case 2:
                if(year%400==0 || (year%4==0 && year%100!=0)) {
                    System.out.println("February "+year+" has 29 days");
                }
                else{
                    System.out.println("February "+year+" has 28 days");
                }
                break;
            default:
                System.out.println("Invalid month number");
        }
    }
}
