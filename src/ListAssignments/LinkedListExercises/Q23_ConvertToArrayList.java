package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q23_ConvertToArrayList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        ArrayList<String> arrayList = new ArrayList<>(list);
        System.out.println(arrayList);
    }
}
