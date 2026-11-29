package day09;
public class Q33_StringInterleavings {
    public static void interleave(String str1, String str2, String result) {
        if (str1.isEmpty() && str2.isEmpty()) {
            System.out.println(result);
            return;
        }
        if (!str1.isEmpty()) {
            interleave(str1.substring(1), str2, result + str1.charAt(0));
        }
        if (!str2.isEmpty()) {
            interleave(str1, str2.substring(1), result + str2.charAt(0));
        }
    }
    public static void main(String[] args) {
        String str1 = "WX";
        String str2 = "YZ";
        System.out.println("The given strings are: " + str1 + " " + str2);
        System.out.println("The interleavings strings are:");
        interleave(str1, str2, "");
    }
}