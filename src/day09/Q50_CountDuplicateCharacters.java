package day09;
public class Q50_CountDuplicateCharacters {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        int[] frequency = new int[65536];
        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }
        System.out.println("The given string is: " + str);
        System.out.println("The duplicate characters and counts are:");
        boolean found = false;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 1) {
                System.out.println((char) i + " appears " + frequency[i] + " times");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No duplicate characters found.");
        }
    }
}