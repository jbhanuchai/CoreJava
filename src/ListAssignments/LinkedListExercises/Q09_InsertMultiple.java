package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q09_InsertMultiple {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.addAll(1,Arrays.asList("Yellow","Black"));
        System.out.println(list);
    }
}
