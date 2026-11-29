package day09;

public class Q25_ReplaceAllSubstrings {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        String newString = str.replaceAll("fox", "cat");
        System.out.println("Original string: " + str);
        System.out.println("New String: " + newString);
    }
}