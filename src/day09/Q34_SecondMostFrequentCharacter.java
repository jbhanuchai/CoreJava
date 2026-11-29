package day09;
public class Q34_SecondMostFrequentCharacter {
    public static void main(String[] args) {
        String str = "successes";
        int[] frequency = new int[256];
        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }
        int first = 0;
        int second = 0;
        char secondChar = '\0';
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > first) {
                second = first;
                first = frequency[i];
            } else if (frequency[i] > second && frequency[i] < first) {
                second = frequency[i];
            }
        }
        System.out.println("The given string is: " + str);
        if (second == 0) {
            System.out.println("No second most frequent character found.");
        } else {
            for (int i = 0; i < frequency.length; i++) {
                if (frequency[i] == second) {
                    secondChar = (char) i;
                    break;
                }
            }
            System.out.println("The second most frequent char in the string is: " + secondChar);
        }
    }
}