package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q05_InsertAtPosition {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.add(1,"Yellow");
        System.out.println(list);
    }
}
