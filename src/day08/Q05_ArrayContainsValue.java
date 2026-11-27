package day08;

import java.util.Arrays;
import java.util.Scanner;
public class Q05_ArrayContainsValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {23,3,5,2,4};
        System.out.println("Original array: "+Arrays.toString(numbers));
        System.out.print("Enter the value to search: ");
        int value = sc.nextInt();
        boolean found = false;
        for(int number : numbers){
            if (number==value) {
                found = true;
                break;
            }
        }
        if(found){
            System.out.println("The array contains " + value);
        }
        else{
            System.out.println("The array does not contain " + value);
        }
    }
}
