package day09;

import java.nio.charset.StandardCharsets;

public class Q16_StringToByteArray {
    public static void main(String[] args) {
        String str = "This is a sample String.";
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        String newString = new String(bytes,StandardCharsets.UTF_8);
        System.out.println("The new String equals "+newString);
    }
}