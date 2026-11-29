package day09;

public class Q26_StringStartsWith {
    public static void main(String[] args) {
        String str1 = "Red is favorite color.";
        String str2 = "Orange is also my favorite color.";
        String prefix = "Red";
        System.out.println(str1 + " starts with " + prefix + "? " + str1.startsWith(prefix));
        System.out.println(str2 + " starts with " + prefix + "? " + str2.startsWith(prefix));
    }
}