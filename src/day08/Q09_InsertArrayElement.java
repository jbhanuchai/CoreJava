package day08;

import java.util.Arrays;
import java.util.Scanner;
public class Q09_InsertArrayElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {23,3,5,2,4};
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.print("Enter the element to insert: ");
        int value = sc.nextInt();
        System.out.print("Enter the index to insert: ");
        int index = sc.nextInt();
        if(index<0 || index>numbers.length){
            System.out.println("Invalid insertion index.");
        }
        else{
            int[] newArray = new int[numbers.length + 1];
            for(int i=0;i<index;i++){
                newArray[i] = numbers[i];
            }
            newArray[index] = value;
            for(int i=index; i<numbers.length;i++){
                newArray[i+1]=numbers[i];
            }
            System.out.println("Inserted element: "+value);
            System.out.println("Inserted at index: "+index);
            System.out.println("Array after insertion: "+Arrays.toString(newArray));
        }
    }
}