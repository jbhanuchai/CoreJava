package day05;

import java.util.Scanner;

public class Q18_VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if(age<0){
            System.out.println("Invalid age");
        }
        else{
            int eligibility = (age>=18)?1:0;
            switch(eligibility){
                case 1:
                    System.out.println("Eligible to vote");
                    break;
                case 0:
                    System.out.println("Not eligible to vote");
                    break;
            }
        }
    }
}

