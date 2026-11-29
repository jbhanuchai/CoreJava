package day09;
public class Q49_FirstNonRepeatingStream {
    public static void main(String[] args) {
        String str = "godisgood";
        int[] frequency = new int[65536];
        System.out.println("String: " + str);
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            frequency[ch]++;
            System.out.println("Reading: " + ch);
            boolean found = false;
            for (int j = 0; j <= i; j++) {
                char current = str.charAt(j);
                if (frequency[current] == 1) {
                    System.out.println("The first non-repeating character so far is: " + current);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("No non-repeating character found.");
            }
        }
    }
}