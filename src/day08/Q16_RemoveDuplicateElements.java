package day08;

import java.util.Arrays;

public class Q16_RemoveDuplicateElements {
    public static void main(String[] args) {
        int[] numbers = {23,3,5,2,4,3,5};
        System.out.println("Original array: "+Arrays.toString(numbers));
        int[] temp = new int[numbers.length];
        int cnt = 0;
        for(int i = 0; i < numbers.length; i++) {
            boolean isDuplicate = false;
            for(int j=0;j<cnt;j++){
                if(numbers[i]==temp[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(!isDuplicate){
                temp[cnt] = numbers[i];
                cnt++;
            }
        }
        int[] newArray = Arrays.copyOf(temp, cnt);
        System.out.println("Array after removing duplicates: "+Arrays.toString(newArray));
        System.out.println("Number of duplicate occurrences removed: "+(numbers.length - cnt));
    }
}
