package day09;

public class Q19_AlphabetIndex {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        for (char ch='a'; ch<='z';ch++) {
            System.out.println(ch+" : "+str.indexOf(ch));
        }
    }
}