package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q06_InsertFirstLast {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.addFirst("Yellow");
        list.addLast("Black");
        System.out.println(list);
    }
}
