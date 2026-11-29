package day09;

public class Q20_StringIntern {
    public static void main(String[] args) {
        String str1 = "Java";
        String str2 = new String("Java");
        String str3 = str2.intern();
        System.out.println("str1 == str2? "+(str1==str2));
        System.out.println("str1 == str3? "+(str1==str3));
    }
}