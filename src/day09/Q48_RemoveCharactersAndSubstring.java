package day09;
public class Q48_RemoveCharactersAndSubstring {
    public static void main(String[] args) {
        String str = "abrambabasc";
        String result = str.replace("b", "").replace("ac", "");
        System.out.println("The given string is: " + str);
        System.out.println("After removing the new string is: " + result);
    }
}