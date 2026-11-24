package day05;

import java.util.Scanner;

public class Q8_VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an alphabet: ");
        String input = sc.nextLine();
        if(input.length()!=1){
            System.out.println("Error: Enter a single character");
        }
        else{
            char ch = input.toLowerCase().charAt(0);
            if (ch<'a' || ch>'z'){
                System.out.println("Error: Enter an alphabet");
            }
            else if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                System.out.println("Letter "+ch+"is Vowel");
            }
            else{
                System.out.println("Letter "+ch+" is Consonant");
            }
        }
    }
}
