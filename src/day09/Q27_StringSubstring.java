package day09;

public class Q27_StringSubstring {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        String newString = str.substring(10, 25);
        System.out.println("old = " + str);
        System.out.println("new = " + newString);
    }
}