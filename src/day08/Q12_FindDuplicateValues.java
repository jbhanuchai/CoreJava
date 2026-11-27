package day08;

import java.util.Arrays;
public class Q12_FindDuplicateValues {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4,3,5};
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.println("Duplicate values:");
        for(int i=0;i<numbers.length;i++){
            for(int j=i+1;j<numbers.length;j++){
                if(numbers[i] == numbers[j]){
                    System.out.println(numbers[i]);
                    break;
                }
            }
        }
    }
}
