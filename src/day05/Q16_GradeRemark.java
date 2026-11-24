package day05;

import java.util.Scanner;

public class Q16_GradeRemark {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your grade (A to F): ");
        String grade = sc.next().toUpperCase();
        switch(grade){
            case "A":
                System.out.println("Excellent");
                break;
            case "B":
                System.out.println("Very Good");
                break;
            case "C":
                System.out.println("Good");
                break;
            case "D":
                System.out.println("Satisfactory");
                break;
            case "E":
                System.out.println("Needs Improvement");
                break;
            case "F":
                System.out.println("Fail");
                break;
            default:
                System.out.println("Invalid grade");
        }
    }
}
