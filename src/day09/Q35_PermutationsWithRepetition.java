package day09;
public class Q35_PermutationsWithRepetition {
    public static void permute(String str, String result) {
        if (result.length() == str.length()) {
            System.out.println(result);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            permute(str, result + str.charAt(i));
        }
    }
    public static void main(String[] args) {
        String str = "PQR";
        System.out.println("The given string is: " + str);
        System.out.println("The permuted strings are:");
        permute(str, "");
    }
}