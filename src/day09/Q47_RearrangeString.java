package day09;
public class Q47_RearrangeString {
    public static String rearrange(String str, int d) {
        int[] frequency = new int[256];
        int[] nextPosition = new int[256];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }
        for (int i = 0; i < str.length(); i++) {
            int selected = -1;
            int max = 0;
            for (int j = 0; j < frequency.length; j++) {
                if (frequency[j] > max && nextPosition[j] <= i) {
                    selected = j;
                    max = frequency[j];
                }
            }
            if (selected == -1) {
                return "Rearrangement not possible";
            }
            result.append((char) selected);
            frequency[selected]--;
            nextPosition[selected] = i + d;
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String str = "accessories";
        int d = 3;
        System.out.println("The given string is: " + str);
        System.out.println("The string after arrange newly is:");
        System.out.println(rearrange(str, d));
    }
}