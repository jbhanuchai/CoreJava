package day08;

import java.util.Arrays;
public class Q08_CopyArray {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4};
        int[] newArray = new int[numbers.length];
        for(int i=0;i<numbers.length;i++){
            newArray[i] = numbers[i];
        }
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.println("Copied array: "+Arrays.toString(newArray));
    }
}
