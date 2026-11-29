package day09;
public class Q40_DivideString {
    public static void main(String[] args) {
        String str = "abcdefghijklmnopqrstuvwxy";
        int n = 5;
        System.out.println("The given string is: " + str);
        if (n <= 0 || str.length() % n != 0) {
            System.out.println("The string cannot be divided into equal parts.");
        } else {
            int partLength = str.length() / n;
            System.out.println("The string divided into " + n + " parts and they are:");
            for (int i = 0; i < n; i++) {
                System.out.println(str.substring(i * partLength, (i + 1) * partLength));
            }
        }
    }
}