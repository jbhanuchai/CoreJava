package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q03_InsertFirst {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        list.add(0,"Yellow");
        System.out.println(list);
    }
}
