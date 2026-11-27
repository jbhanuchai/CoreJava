package day08;

import java.util.Arrays;
public class Q11_ReverseArray {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4};
        System.out.println("Original array: "+Arrays.toString(numbers));
        for (int i=0;i<numbers.length/2;i++){
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length-1-i];
            numbers[numbers.length-1-i]=temp;
        }
        System.out.println("Reversed array: "+Arrays.toString(numbers));
    }
}