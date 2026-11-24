package day05;

import java.util.Scanner;

public class Q12_VowelOrConsonantSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input an alphabet: ");
        String input = sc.nextLine();
        if (input.length()!=1) {
            System.out.println("Invalid input");
        }
        else{
            char ch = input.charAt(0);
            if ((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')) {
                ch = Character.toLowerCase(ch);
                switch (ch) {
                    case 'a':
                    case 'e':
                    case 'i':
                    case 'o':
                    case 'u':
                        System.out.println("Letter "+ch+" is Vowel");
                        break;
                    default:
                        System.out.println("Letter "+ch+" is Consonant");
                }
            }
            else{
                System.out.println("Invalid input");
            }
        }
    }
}
