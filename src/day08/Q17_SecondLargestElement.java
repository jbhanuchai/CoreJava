package day08;

import java.util.Arrays;
public class Q17_SecondLargestElement {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4};
        System.out.println("Original array: "+Arrays.toString(numbers));
        long l = Long.MIN_VALUE;
        long sndl = Long.MIN_VALUE;
        for(int number : numbers){
            if(number>l){
                sndl = l;
                l = number;
            } 
            else if(number>sndl && number<l){
                sndl = number;
            }
        }
        if(sndl==Long.MIN_VALUE){
            System.out.println("No second largest element exists.");
        }
        else{
            System.out.println("largest element: "+l);
            System.out.println("Second largest element: "+sndl);
        }
    }
}
