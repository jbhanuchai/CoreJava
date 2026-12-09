package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q21_PeekLast {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        System.out.println(list.peekLast());
        System.out.println(list);
    }
}
