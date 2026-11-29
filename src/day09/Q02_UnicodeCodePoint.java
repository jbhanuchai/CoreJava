package day09;

public class Q02_UnicodeCodePoint {
    public static void main(String[] args) {
        String str = "google.com";
        int cp1 = str.codePointAt(0);
        int cp2 = str.codePointAt(5);
        System.out.println("Original String : "+str);
        System.out.println("Character(unicode point) = "+cp1);
        System.out.println("Character(unicode point) = "+cp2);
    }
}