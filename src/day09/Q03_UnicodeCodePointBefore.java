package day09;

public class Q03_UnicodeCodePointBefore {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        int cp1 = str.codePointBefore(1);
        int cp2 = str.codePointBefore(11);
        System.out.println("Original String : "+str);
        System.out.println("Character(unicode point) = "+cp1);
        System.out.println("Character(unicode point) = "+cp2);
    }
}