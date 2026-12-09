package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q26_Replace {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.set(1,"Yellow");
        System.out.println(list);
    }
}
