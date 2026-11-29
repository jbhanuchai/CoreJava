package day09;
import java.util.Arrays;
public class Q37_LongestUniqueSubstring {
    public static void main(String[] args) {
        String str = "pickoutthelongestsubstring";
        String longest = "";
        for (int i = 0; i < str.length(); i++) {
            String current = "";
            for (int j = i; j < str.length(); j++) {
                char ch = str.charAt(j);
                if (current.indexOf(ch) != -1) {
                    break;
                }
                current = current + ch;
            }
            if (current.length() >= longest.length()) {
                longest = current;
            }
        }
        System.out.println("Input String : " + str);
        System.out.println("The longest substring : " + Arrays.toString(longest.toCharArray()));
        System.out.println("The longest Substring Length : " + longest.length());
    }
}