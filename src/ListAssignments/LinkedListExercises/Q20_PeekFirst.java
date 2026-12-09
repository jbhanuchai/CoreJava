package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q20_PeekFirst {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        System.out.println(list.peekFirst());
        System.out.println(list);
    }
}
