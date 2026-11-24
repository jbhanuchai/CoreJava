package day05;

import java.util.Scanner;

public class Q11_Gender {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter gender (M/F): ");
        String gender = sc.nextLine();
        switch(gender){
            case "M":
            case "m":
                System.out.println("Male");
                break;
            case "F":
            case "f":
                System.out.println("Female");
                break;
            default:
                System.out.println("Invalid gender");
        }
    }
}
