package day09;
public class Q41_RemoveMaskCharacters {
    public static void main(String[] args) {
        String str = "the quick brown fox";
        String mask = "queen";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (mask.indexOf(ch) == -1) {
                result = result + ch;
            }
        }
        System.out.println("The given string is: " + str);
        System.out.println("The given mask string is: " + mask);
        System.out.println("The new string is:");
        System.out.println(result);
    }
}