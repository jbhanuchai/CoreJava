package day09;
public class Q42_WordsContainingCharacters {
    public static boolean containsAll(String word, String target) {
        String temp = word;
        for (int i = 0; i < target.length(); i++) {
            int index = temp.indexOf(target.charAt(i));
            if (index == -1) {
                return false;
            }
            temp = temp.substring(0, index) + temp.substring(index + 1);
        }
        return true;
    }
    public static void main(String[] args) {
        String[] words = {"rabbit", "bribe", "dog"};
        String target = "bib";
        System.out.println("The given strings are: " + String.join(" ", words));
        System.out.println("The given word is: " + target);
        System.out.println("The strings containing all the letters of the given word are:");
        for (String word : words) {
            if (containsAll(word, target)) {
                System.out.println(word);
            }
        }
    }
}