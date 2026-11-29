package day09;
import java.util.Arrays;

public class Q17_StringToCharArray {
    public static void main(String[] args) {
        String str = "Java Exercises";
        char[] arr = str.toCharArray();
        System.out.println("The char array equals " + arr);
        System.out.println("Character array: " + Arrays.toString(arr));
    }
}