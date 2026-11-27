package day08;

import java.util.Arrays;
public class Q18_SecondSmallestElement {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4};
        System.out.println("Original array: "+Arrays.toString(numbers));
        long sml = Long.MAX_VALUE;
        long sndsml = Long.MAX_VALUE;
        for(int number : numbers){
            if(number<sml){
                sndsml = sml;
                sml = number;
            }
            else if(number<sndsml && number>sml){
                sndsml = number;
            }
        }
        if(sndsml==Long.MAX_VALUE){
            System.out.println("No second sml element exists.");
        }
        else{
            System.out.println("sml element: "+sml);
            System.out.println("Second sml element: "+sndsml);
        }
    }
}
