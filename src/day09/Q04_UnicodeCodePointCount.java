package day09;

public class Q04_UnicodeCodePointCount {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        int cnt = str.codePointCount(1,10);
        System.out.println("Original String : "+str);
        System.out.println("Codepoint count = "+cnt);
    }
}
