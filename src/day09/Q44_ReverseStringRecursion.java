package day09;
public class Q44_ReverseStringRecursion {
    public static String reverse(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }
    public static void main(String[] args) {
        String str = "The quick brown fox jumps";
        System.out.println("The given string is: " + str);
        System.out.println("The string in reverse order is:");
        System.out.println(reverse(str));
    }
}