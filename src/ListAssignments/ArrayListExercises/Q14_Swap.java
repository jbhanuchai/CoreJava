package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q14_Swap {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        Collections.swap(list,0,2);
        System.out.println(list);
    }
}
