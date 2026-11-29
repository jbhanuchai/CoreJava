package day09;

public class Q23_StringRegionMatches {
    public static void main(String[] args) {
        String str1 = "Shanghai is a beautiful city.";
        String str2 = "I have visited many places. Shanghai is one of them.";
        System.out.println("str1[0 - 7] == str2[28 - 35]? " + str1.regionMatches(0, str2, 28, 8));
        System.out.println("str1[9 - 15] == str2[9 - 15]? " + str1.regionMatches(9, str2, 9, 7));
    }
}