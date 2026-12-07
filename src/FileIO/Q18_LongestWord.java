import java.io.*;
import java.util.*;
public class Q18_LongestWord {
    public static void main(String[] args) throws Exception {
        String longest = "";
        try (Scanner sc = new Scanner(new File("sample/input.txt"))) {
            sc.useDelimiter("[^a-zA-Z0-9]+");
            while (sc.hasNext()) {
                String word = sc.next();
                if (word.length() > longest.length()) longest = word;
            }
        }
        System.out.println("Longest word: " + longest);
    }
}
