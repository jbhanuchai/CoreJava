package day09;

public class Q01_CharacterAtIndex {
    public static void main(String[] args) {
        String str = "Java Exercises!";
        char ch1 = str.charAt(0);
        char ch2 = str.charAt(10);
        System.out.println("Original String = "+str);
        System.out.println("The character at position 0 is "+ch1);
        System.out.println("The character at position 10 is "+ch2);
    }
}