package day08;

import java.util.Arrays;
import java.util.Scanner;
public class Q06_FindArrayIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {23,3,5,2,4};
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.print("Enter the element to search: ");
        int value = sc.nextInt();
        int index = -1;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i] == value){
                index=i;
                break;
            }
        }
        if (index!=-1){
            System.out.println("Element "+value+" is found at index: "+index);
        }
        else {
            System.out.println("Element "+value+" is not found in the array.");
        }
    }
}
