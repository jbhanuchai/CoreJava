package day01;

public class Q12_CompareNumbers {
    public static void main(String[] args){
        int a = -10;
        int b = 5;
        System.out.println("Signed comparison: "+Integer.compare(a, b));
        System.out.println("Unsigned comparison: "+Integer.compareUnsigned(a, b));
    }
}
