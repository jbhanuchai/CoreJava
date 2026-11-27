package day08;

import java.util.Arrays;
public class Q13_FindDuplicateStrings {
    public static void main(String[] args) {
        String[] names = {"Rama","Krishna","Shiva","Rama","Krishna"};
        System.out.println("Original array: "+Arrays.toString(names));
        System.out.println("Duplicate values:");
        boolean found = false;
        for(int i=0;i<names.length;i++){
            boolean alreadyChecked=false;
            for(int k=0;k<i;k++){
                if(names[i].equals(names[k])){
                    alreadyChecked = true;
                    break;
                }
            }
            if(alreadyChecked){
                continue;
            }
            for(int j=i+1;j<names.length;j++){
                if(names[i].equals(names[j])){
                    System.out.println(names[i]);
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("No duplicate values found.");
        }
    }
}
