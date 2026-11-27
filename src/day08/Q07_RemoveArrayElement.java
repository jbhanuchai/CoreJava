package day08;

import java.util.Arrays;
import java.util.Scanner;
public class Q07_RemoveArrayElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {23,3,5,2,4};
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.print("Enter the element to remove: ");
        int value = sc.nextInt();
        int index = -1;
        for (int i=0;i<numbers.length;i++){
            if (numbers[i]==value) {
                index=i;
                break;
            }
        }
        if(index==-1){
            System.out.println("Element "+value+" is not found in the array.");
        }
        else{
            int[] newArray = new int[numbers.length-1];
            int j = 0;
            for(int i=0;i<numbers.length;i++){
                if(i!=index){
                    newArray[j]=numbers[i];
                    j++;
                }
            }
            System.out.println("Removed element: "+value);
            System.out.println("Array after removal: "+Arrays.toString(newArray));
        }
    }
}
