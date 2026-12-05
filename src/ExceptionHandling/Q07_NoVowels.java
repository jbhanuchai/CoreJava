package ExceptionHandling;
public class Q07_NoVowels {
    static void checkVowels(String text) throws Exception {
        for (int i = 0; i < text.length(); i++) {
            if ("aeiouAEIOU".indexOf(text.charAt(i)) != -1) {
                System.out.println("String contains vowels.");
                return;
            }
        }
        throw new Exception("String does not contain vowels.");
    }
    public static void main(String[] args) {
        try {
            checkVowels("rhythm");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
