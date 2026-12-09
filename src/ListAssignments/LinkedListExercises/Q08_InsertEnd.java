package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q08_InsertEnd {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.offerLast("Yellow");
        System.out.println(list);
    }
}
