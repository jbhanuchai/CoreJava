package day08;

import java.util.Arrays;
public class Q04_AverageOfArray {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4};
        int sum = 0;
        for(int number : numbers){
            sum += number;
        }
        double average = (double)sum/numbers.length;
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.println("Sum of array elements: "+sum);
        System.out.println("Number of elements: "+numbers.length);
        System.out.println("Average of array elements: "+average);
    }
}
