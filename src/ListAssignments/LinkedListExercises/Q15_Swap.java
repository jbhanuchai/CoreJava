package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q15_Swap {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        Collections.swap(list,0,2);
        System.out.println(list);
    }
}
