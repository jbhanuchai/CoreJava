package day09;

public class Q18_StringHashCode {
    public static void main(String[] args) {
        String str = "Python Exercises.";
        int hash = str.hashCode();
        System.out.println("The hash for " + str + " is " + hash);
    }
}