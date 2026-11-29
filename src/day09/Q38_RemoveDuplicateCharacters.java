package day09;
public class Q38_RemoveDuplicateCharacters {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (result.indexOf(ch) == -1) {
                result = result + ch;
            }
        }
        System.out.println("The given string is: " + str);
        System.out.println("After removing duplicates characters the new string is: " + result);
    }
}