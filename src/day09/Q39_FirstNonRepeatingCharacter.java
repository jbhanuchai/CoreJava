package day09;
public class Q39_FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "gibblegabbler";
        System.out.println("The given string is: " + str);
        boolean found = false;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                System.out.println("The first non repeated character in String is: " + ch);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No non repeating character found.");
        }
    }
}