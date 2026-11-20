package day01;

import java.math.BigInteger;

public class Q14_BigInteger {
    public static void main(String[] args){
        BigInteger n = new BigInteger("12345");
        System.out.println("Byte: "+n.byteValue());
        System.out.println("Short: "+n.shortValue());
        System.out.println("Int: "+n.intValue());
        System.out.println("Long: "+n.longValue());
        System.out.println("Float: "+n.floatValue());
        System.out.println("Double: "+n.doubleValue());
    }
}
