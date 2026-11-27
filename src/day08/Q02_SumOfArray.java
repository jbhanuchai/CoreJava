package day08;

import java.util.Arrays;
public class Q02_SumOfArray {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4};
        int sum = 0;
        for(int i=0;i<numbers.length;i++){
            sum = sum+numbers[i];
        }
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.println("Sum of array elements: "+sum);
    }
}
