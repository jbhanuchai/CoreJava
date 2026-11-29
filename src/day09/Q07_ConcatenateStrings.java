package day09;

public class Q07_ConcatenateStrings {
    public static void main(String[] args) {
        String str1 = "PHP Exercises and ";
        String str2 = "Python Exercises";
        System.out.println("String 1: "+str1);
        System.out.println("String 2: "+str2);
        String result = str1.concat(str2);
        System.out.println("The concatenated string: " + result);
    }
}