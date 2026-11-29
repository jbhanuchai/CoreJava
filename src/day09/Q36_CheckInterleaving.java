package day09;
public class Q36_CheckInterleaving {
    public static boolean isInterleaving(String str1, String str2, String target) {
        if (str1.length() + str2.length() != target.length()) {
            return false;
        }
        int i = 0;
        int j = 0;
        for (int k = 0; k < target.length(); k++) {
            if (i < str1.length() && target.charAt(k) == str1.charAt(i)) {
                i++;
            } else if (j < str2.length() && target.charAt(k) == str2.charAt(j)) {
                j++;
            } else {
                return false;
            }
        }
        return i == str1.length() && j == str2.length();
    }
    public static void main(String[] args) {
        String str1 = "MNO";
        String str2 = "PQ";
        String target1 = "PMQNO";
        String target2 = "PNQMO";
        System.out.println("The given string is: " + target1);
        System.out.println("The interleaving strings are " + str1 + " and " + str2);
        System.out.println("The given string is interleaving: " + isInterleaving(str1, str2, target1));
        System.out.println();
        System.out.println("The given string is: " + target2);
        System.out.println("The interleaving strings are " + str1 + " and " + str2);
        System.out.println("The given string is interleaving: " + isInterleaving(str1, str2, target2));
    }
}