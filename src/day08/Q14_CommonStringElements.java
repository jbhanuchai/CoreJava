package day08;

import java.util.Arrays;
public class Q14_CommonStringElements {
    public static void main(String[] args) {
        String[] array1 = {"Rama","Krishna","Shiva","Vishnu"};
        String[] array2 = {"Krishna","Brahma","Rama","Ganesha"};
        System.out.println("First array: "+Arrays.toString(array1));
        System.out.println("Second array: "+Arrays.toString(array2));
        System.out.println("Common elements:");
        boolean found = false;
        for(int i=0;i<array1.length;i++){
            for(int j = 0; j < array2.length; j++){
                if(array1[i].equals(array2[j])){
                    System.out.println(array1[i]);
                    found = true;
                    break;
                }
            }
        }
        if (!found){
            System.out.println("No common elements found.");
        }
    }
}
