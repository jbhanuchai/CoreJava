package day09;
public class Q46_ReverseEveryWord {
    public static String reverseWord(String word) {
        String result = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            result = result + word.charAt(i);
        }
        return result;
    }
    public static void main(String[] args) {
        String str = "This is a test string";
        String[] words = str.split(" ");
        String result = "";
        for (String word : words) {
            result = result + reverseWord(word) + " ";
        }
        System.out.println("The given string is: " + str);
        System.out.println("The string reversed word by word is:");
        System.out.println(result.trim());
    }
}