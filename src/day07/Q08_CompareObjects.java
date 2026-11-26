package day07;

public class Q08_CompareObjects {
    public static void main(String[] args) {
        String str1 = new String("Java");
        String str2 = new String("Java");
        String str3 = str1;
        System.out.println("String 1: "+str1);
        System.out.println("String 2: "+str2);
        System.out.println("String 3: "+str3);
        System.out.println("Comparing references using ==:");
        System.out.println("str1 == str2: "+(str1==str2));
        System.out.println("str1 == str3: "+(str1==str3));
        System.out.println("Comparing contents using equals():");
        System.out.println("str1.equals(str2): "+str1.equals(str2));
        System.out.println("str1.equals(str3): "+str1.equals(str3));
    }
}
