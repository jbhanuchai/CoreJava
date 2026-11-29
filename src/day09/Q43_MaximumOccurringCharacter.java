package day09;
public class Q43_MaximumOccurringCharacter {
    public static void main(String[] args) {
        String str = "test string";
        int[] frequency = new int[65536];
        int max = 0;
        char maxChar = '\0';
        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (frequency[ch] > max) {
                max = frequency[ch];
                maxChar = ch;
            }
        }
        System.out.println("The given string is: " + str);
        System.out.println("Max occurring character in the given string is: " + maxChar);
    }
}