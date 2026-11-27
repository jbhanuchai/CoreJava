package day08;

import java.util.Arrays;
public class Q10_MaximumAndMinimum {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4};
        int max = numbers[0];
        int min = numbers[0];
        for (int i=1;i<numbers.length;i++){
            if (numbers[i]>max){
                max = numbers[i];
            }
            if (numbers[i]<min){
                min = numbers[i];
            }
        }
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.println("Maximum value: "+max);
        System.out.println("Minimum value: "+min);
    }
}
