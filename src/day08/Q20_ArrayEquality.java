package day08;

import java.util.Arrays;
public class Q20_ArrayEquality {
    public static void main(String[] args) {
        int[] array1 = {23,3,5,2,4};
        int[] array2 = {23,3,5,2,4};
        System.out.println("First array: "+Arrays.toString(array1));
        System.out.println("Second array: "+Arrays.toString(array2));
        boolean isEqual = true;
        if (array1.length!=array2.length){
            isEqual = false;
        }
        else{
            for(int i=0;i<array1.length;i++){
                if(array1[i]!=array2[i]){
                    isEqual = false;
                    break;
                }
            }
        }
        if(isEqual){
            System.out.println("Both arrays are equal.");
        }
        else{
            System.out.println("Both arrays are not equal.");
        }
    }
}
