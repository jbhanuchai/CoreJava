package day01;

public class Q10_SeparateDigits {
    public static void main(String[] args){
        int n = 123456;
        int div = 100000;
        while (div>0) {
            System.out.print((n/div)%10+" ");
            div = div / 10;
        }
    }
}
