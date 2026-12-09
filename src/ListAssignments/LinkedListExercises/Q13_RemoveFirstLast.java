package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q13_RemoveFirstLast {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.removeFirst();
        list.removeLast();
        System.out.println(list);
    }
}
