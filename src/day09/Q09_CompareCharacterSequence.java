package day09;

public class Q09_CompareCharacterSequence {
    public static void main(String[] args) {
        String str1 = "example.com";
        String str2 = "Example.com";
        CharSequence sequence = "example.com";
        System.out.println("Comparing "+str1+" and "+sequence+": "+str1.contentEquals(sequence));
        System.out.println("Comparing "+str2+" and "+sequence+": "+str2.contentEquals(sequence));
    }
}
