package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q07_InsertFront {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.offerFirst("Yellow");
        System.out.println(list);
    }
}
