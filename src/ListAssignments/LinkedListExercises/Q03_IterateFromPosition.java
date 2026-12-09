package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q03_IterateFromPosition {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        ListIterator<String> it = list.listIterator(1);
        while (it.hasNext()) System.out.println(it.next());
    }
}
