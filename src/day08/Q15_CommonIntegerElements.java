package day08;

import java.util.Arrays;
public class Q15_CommonIntegerElements {
    public static void main(String[] args) {
        int[] array1 = {23,3,5,2,4};
        int[] array2 = {10,5,20,3,30};
        System.out.println("First array: "+Arrays.toString(array1));

        System.out.println("Second array: "+Arrays.toString(array2));
        System.out.println("Common elements:");
        boolean found = false;
        for(int i=0;i<array1.length;i++){
            for(int j=0;j<array2.length;j++){
                if(array1[i]==array2[j]){
                    System.out.println(array1[i]);
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("No common elements found.");
        }
    }
}
